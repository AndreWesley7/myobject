package com.oceandatum.catalog.api.common;

import com.linkedin.data.DataMap;
import com.linkedin.data.collections.CheckedMap;
import com.linkedin.data.collections.CheckedUtil;
import com.linkedin.data.schema.DataSchema;
import com.linkedin.data.schema.TyperefDataSchema;
import com.linkedin.data.schema.UnionDataSchema;
import com.linkedin.data.template.DataTemplateUtil;
import com.linkedin.data.template.HasTyperefInfo;
import com.linkedin.data.template.TyperefInfo;
import com.linkedin.data.template.UnionTemplate;
import com.oceandatum.catalog.api.io.SubTypes;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据任务子类型 Union 类型
 * 支持预定义的枚举类型或自定义字符串类型
 * union[DataJobTypeEnum, string]
 */
public class DataJobSubTypeEnum extends UnionTemplate implements HasTyperefInfo {
    private static final UnionDataSchema SCHEMA;
    private DataJobTypeEnum _enumMember = null;
    private String _stringMember = null;
    private ChangeListener __changeListener = new ChangeListener(this);

    private static final DataSchema MEMBER_Enum;
    public static final String MEMBERKEY_Enum = "com.oceandatum.catalog.api.common.DataJobTypeEnum";
    private static final DataSchema MEMBER_String;
    public static final String MEMBERKEY_String = "string";
    private static final TyperefInfo TYPEREFINFO;

    // 预定义的数据任务类型枚举
    public enum DataJobTypeEnum {
        /** 数据同步任务 */
        ROCKET("ROCKET", "数据同步任务"),
        /** 接口同步任务 */
        ROCKET_INTERFACE("ROCKETINTERFACE", "接口同步任务"),
        /** 数据质检任务 */
        DATA_QUALITY("DATAQUALITY", "数据质检任务"),
        /** 数据开发任务 */
        DATA_FLOW("DATAFLOW", "数据开发任务"),
        /** 机器学习任务 */
        ML("ML", "机器学习任务"),
        /** 机器学习模型应用任务 */
        ML_APP("MLAPP", "机器学习模型应用任务");

        private final String code;
        private final String description;

        DataJobTypeEnum(String code, String description) {
            this.code = code;
            this.description = description;
        }

        public String getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }

        /**
         * 从枚举名称获取枚举值
         */
        public static DataJobTypeEnum fromName(String name) {
            if (name == null) {
                return null;
            }
            try {
                return DataJobTypeEnum.valueOf(name);
            } catch (IllegalArgumentException e) {
                return null;
            }
        }

        @Override
        public String toString() {
            return code;
        }
    }

    public DataJobSubTypeEnum() {
        super(new DataMap(2, 0.75F), SCHEMA);
        this.addChangeListener(this.__changeListener);
    }

    public DataJobSubTypeEnum(Object data) {
        super(data, SCHEMA);
        this.addChangeListener(this.__changeListener);
    }

    public static UnionDataSchema dataSchema() {
        return SCHEMA;
    }

    /**
     * 创建枚举类型的 Union
     */
    public static DataJobSubTypeEnum create(DataJobTypeEnum value) {
        DataJobSubTypeEnum newUnion = new DataJobSubTypeEnum();
        newUnion.setEnum(value);
        return newUnion;
    }

    /**
     * 创建字符串类型的 Union
     */
    public static DataJobSubTypeEnum create(String value) {
        DataJobSubTypeEnum newUnion = new DataJobSubTypeEnum();
        newUnion.setString(value);
        return newUnion;
    }

    /**
     * 检查当前是否为枚举类型
     */
    public boolean isEnum() {
        return this.memberIs(MEMBERKEY_Enum);
    }

    /**
     * 获取枚举值
     */
    public DataJobTypeEnum getEnum() {
        this.checkNotNull();
        if (this._enumMember != null) {
            return this._enumMember;
        } else {
            Object __rawValue = super._map.get(MEMBERKEY_Enum);
            if (__rawValue instanceof String) {
                String enumName = (String) __rawValue;
                this._enumMember = DataJobTypeEnum.fromName(enumName);
            }
            return this._enumMember;
        }
    }

    /**
     * 设置枚举值
     */
    public void setEnum(DataJobTypeEnum value) {
        this.checkNotNull();
        super._map.clear();
        this._enumMember = value;
        this._stringMember = null;  // 清除另一个成员的缓存
        CheckedUtil.putWithoutChecking(super._map, MEMBERKEY_Enum, value != null ? value.name() : null);
    }

    /**
     * 检查当前是否为字符串类型
     */
    public boolean isString() {
        return this.memberIs(MEMBERKEY_String);
    }

    /**
     * 获取字符串值
     */
    public String getString() {
        this.checkNotNull();
        if (this._stringMember != null) {
            return this._stringMember;
        } else {
            Object __rawValue = super._map.get(MEMBERKEY_String);
            this._stringMember = DataTemplateUtil.coerceStringOutput(__rawValue);
            return this._stringMember;
        }
    }

    /**
     * 设置字符串值
     */
    public void setString(String value) {
        this.checkNotNull();
        super._map.clear();
        this._enumMember = null;  // 清除另一个成员的缓存
        this._stringMember = value;
        CheckedUtil.putWithoutChecking(super._map, MEMBERKEY_String, value);
    }

    /**
     * 获取实际的类型代码（无论是枚举还是字符串）
     */
    public String getCode() {
        if (isEnum()) {
            DataJobTypeEnum enumValue = getEnum();
            return enumValue != null ? enumValue.getCode() : null;
        } else if (isString()) {
            return getString();
        }
        return null;
    }

    /**
     * 根据代码创建 Union（优先使用枚举）
     */
    public static DataJobSubTypeEnum fromCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }

        String trimmedCode = code.trim();

        // 尝试匹配枚举（通过 code 或 name）
        for (DataJobTypeEnum enumValue : DataJobTypeEnum.values()) {
            if (enumValue.getCode().equalsIgnoreCase(trimmedCode) ||
                    enumValue.name().equalsIgnoreCase(trimmedCode)) {
                return create(enumValue);
            }
        }

        // 如果没有匹配的枚举，使用字符串
        return create(code);
    }

    /**
     * 转换为DataHub的SubTypes对象（单个类型）
     */
    public SubTypes toSubTypes() {
        String code = getCode();
        if (code == null) {
            return null;
        }
        return SubTypes.builder()
                .typeNames(List.of(code))
                .build();
    }

    /**
     * 转换为DataHub的SubTypes对象（多个类型）
     */
    public static SubTypes toSubTypes(List<DataJobSubTypeEnum> subTypeUnions) {
        if (subTypeUnions == null || subTypeUnions.isEmpty()) {
            return null;
        }

        List<String> typeNames = new ArrayList<>();
        for (DataJobSubTypeEnum subTypeUnion : subTypeUnions) {
            String code = subTypeUnion.getCode();
            if (code != null && !typeNames.contains(code)) {  // 避免重复
                typeNames.add(code);
            }
        }

        if (typeNames.isEmpty()) {
            return null;
        }

        return SubTypes.builder()
                .typeNames(typeNames)
                .build();
    }

    /**
     * 从DataHub的SubTypes对象转换
     */
    public static List<DataJobSubTypeEnum> fromSubTypes(SubTypes subTypes) {
        if (subTypes == null || subTypes.getTypeNames() == null) {
            return new ArrayList<>();
        }

        List<DataJobSubTypeEnum> result = new ArrayList<>();
        for (String typeName : subTypes.getTypeNames()) {
            DataJobSubTypeEnum subTypeUnion = fromCode(typeName);
            if (subTypeUnion != null) {
                result.add(subTypeUnion);
            }
        }
        return result;
    }

    public TyperefInfo typerefInfo() {
        return TYPEREFINFO;
    }

    @Override
    public DataJobSubTypeEnum clone() throws CloneNotSupportedException {
        DataJobSubTypeEnum __clone = (DataJobSubTypeEnum) super.clone();
        __clone.__changeListener = new ChangeListener(__clone);
        __clone.addChangeListener(__clone.__changeListener);
        return __clone;
    }

    @Override
    public DataJobSubTypeEnum copy() throws CloneNotSupportedException {
        DataJobSubTypeEnum __copy = (DataJobSubTypeEnum) super.copy();
        __copy._enumMember = null;
        __copy._stringMember = null;
        __copy.__changeListener = new ChangeListener(__copy);
        __copy.addChangeListener(__copy.__changeListener);
        return __copy;
    }

    @Override
    public String toString() {
        String code = getCode();
        return code != null ? code : "null";
    }

    static {
        try {
            // 解析 Union Schema
            String schemaText = "[{\"type\":\"enum\",\"name\":\"DataJobTypeEnum\",\"namespace\":\"com.oceandatum.catalog.api.common\",\"symbols\":[\"ROCKET\",\"ROCKETINTERFACE\",\"DATAQUALITY\",\"DATAFLOW\",\"ML\",\"MLAPP\"]},\"string\"]";
            SCHEMA = (UnionDataSchema) DataTemplateUtil.parseSchema(schemaText);

            // 获取 Union 的成员类型
            List<UnionDataSchema.Member> members = SCHEMA.getMembers();
            MEMBER_Enum = members.get(0).getType();  // 第一个成员是 enum
            MEMBER_String = members.get(1).getType();  // 第二个成员是 string

            TYPEREFINFO = new UnionTyperefInfo();
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private static class ChangeListener implements CheckedMap.ChangeListener<String, Object> {
        private final DataJobSubTypeEnum __objectRef;

        private ChangeListener(DataJobSubTypeEnum reference) {
            this.__objectRef = reference;
        }

        @Override
        public void onUnderlyingMapChanged(String key, Object value) {
            if (MEMBERKEY_Enum.equals(key)) {
                this.__objectRef._enumMember = null;
            } else if (MEMBERKEY_String.equals(key)) {
                this.__objectRef._stringMember = null;
            }
        }
    }

    private static final class UnionTyperefInfo extends TyperefInfo {
        private static final TyperefDataSchema SCHEMA;

        public UnionTyperefInfo() {
            super(SCHEMA);
        }

        public static TyperefDataSchema dataSchema() {
            return SCHEMA;
        }

        static {
            try {
                // 解析 Typeref Schema
                String typerefSchemaText = "{\"type\":\"typeref\",\"name\":\"DataJobSubType\",\"namespace\":\"com.oceandatum.catalog.api.common\",\"ref\":[{\"type\":\"enum\",\"name\":\"DataJobTypeEnum\",\"namespace\":\"com.oceandatum.catalog.api.common\",\"symbols\":[\"ROCKET\",\"ROCKETINTERFACE\",\"DATAQUALITY\",\"DATAFLOW\",\"ML\",\"MLAPP\"]},\"string\"]}";
                SCHEMA = (TyperefDataSchema) DataTemplateUtil.parseSchema(typerefSchemaText);
            } catch (Exception e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }
}