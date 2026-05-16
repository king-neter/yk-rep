package com.yqtek.uap.auth.cas.principal;

import org.apereo.cas.authentication.principal.Principal;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CasPrincipal implements Principal {

    private final String id;
    private final Map<String, List<Object>> attributes;

    /**
     * 鍒涘缓 CasPrincipal 瀵硅薄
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
     * 鑾峰彇鏍囪瘑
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
     * 鑾峰彇灞炴€т俊鎭?     *
     * @return: java.util.Map<java.lang.String, java.util.List<java.lang.Object>>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @Override
    public Map<String, List<Object>> getAttributes() {
        return attributes;
    }
}
