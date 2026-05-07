package com.yqtek.uap.server.dto;

import org.apereo.cas.authentication.principal.Principal;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PrincipalResponse {
    private String id;
    private Map<String, List<Object>> attributes;

    /**
     * 创建 PrincipalResponse 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public PrincipalResponse() {
    }

    /**
     * 创建 PrincipalResponse 对象
     *
     * @param: id
     * @param: attributes
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public PrincipalResponse(String id, Map<String, List<Object>> attributes) {
        this.id = id;
        this.attributes = attributes;
    }

    /**
     * 根据主体信息构建响应对象
     *
     * @param: principal
     * @return: com.yqtek.uap.server.dto.PrincipalResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public static PrincipalResponse from(Principal principal) {
        return new PrincipalResponse(principal.getId(), principal.getAttributes());
    }

    /**
     * 获取标识
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getId() {
        return id;
    }

    /**
     * 设置标识
     *
     * @param: id
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * 获取属性信息
     *
     * @return: java.util.Map<java.lang.String, java.util.List<java.lang.Object>>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public Map<String, List<Object>> getAttributes() {
        return attributes;
    }

    /**
     * 设置属性信息
     *
     * @param: attributes
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setAttributes(Map<String, List<Object>> attributes) {
        this.attributes = attributes;
    }

    /**
     * 比较对象是否相等
     *
     * @param: o
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PrincipalResponse that)) {
            return false;
        }
        return Objects.equals(id, that.id)
                && Objects.equals(attributes, that.attributes);
    }

    /**
     * 生成哈希值
     *
     * @return: int
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, attributes);
    }

    /**
     * 转换为字符串
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public String toString() {
        return "PrincipalResponse[id=" + id
                + ", attributes=" + attributes + "]";
    }
}
