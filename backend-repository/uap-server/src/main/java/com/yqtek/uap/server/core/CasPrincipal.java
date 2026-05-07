package com.yqtek.uap.server.core;

import org.apereo.cas.authentication.principal.Principal;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CasPrincipal implements Principal {

    private final String id;
    private final Map<String, List<Object>> attributes;

    /**
     * 创建 CasPrincipal 对象
     *
     * @param: id
     * @param: attributes
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public CasPrincipal(String id, Map<String, List<Object>> attributes) {
        this.id = id;
        this.attributes = new LinkedHashMap<>(attributes == null ? Map.of() : attributes);
    }

    /**
     * 获取标识
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public String getId() {
        return id;
    }

    /**
     * 获取属性信息
     *
     * @return: java.util.Map<java.lang.String, java.util.List<java.lang.Object>>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public Map<String, List<Object>> getAttributes() {
        return attributes;
    }
}
