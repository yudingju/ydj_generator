package ${basePackage}.model;

import lombok.Data;

/**
 * ${description}
 */
@Data
public class DataModel {
<#list modelConfig.model as modelInfo>

    <#if modelInfo.description??>
    /**
     * ${modelInfo.description}
     */
    </#if>
    private ${modelInfo.type} ${modelInfo.fieldName} <#if modelInfo.defaultValue??> = ${modelInfo.defaultValue?c}</#if>;
</#list>
}
