package com.yqtek.uap.server.dto;

import java.util.Objects;

public class ValidateResponse {
    private boolean success;
    private PrincipalResponse principal;
    private String code;
    private String message;

    /**
     * 创建 ValidateResponse 对象
     *
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ValidateResponse() {
    }

    /**
     * 创建 ValidateResponse 对象
     *
     * @param: success
     * @param: principal
     * @param: code
     * @param: message
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public ValidateResponse(boolean success, PrincipalResponse principal, String code, String message) {
        this.success = success;
        this.principal = principal;
        this.code = code;
        this.message = message;
    }

    /**
     * 判断成功状态
     *
     * @return: boolean
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * 设置成功状态
     *
     * @param: success
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setSuccess(boolean success) {
        this.success = success;
    }

    /**
     * 获取主体信息
     *
     * @return: com.yqtek.uap.server.dto.PrincipalResponse
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public PrincipalResponse getPrincipal() {
        return principal;
    }

    /**
     * 设置主体信息
     *
     * @param: principal
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setPrincipal(PrincipalResponse principal) {
        this.principal = principal;
    }

    /**
     * 获取错误编码
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getCode() {
        return code;
    }

    /**
     * 设置错误编码
     *
     * @param: code
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * 获取消息
     *
     * @return: java.lang.String
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public String getMessage() {
        return message;
    }

    /**
     * 设置消息
     *
     * @param: message
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public void setMessage(String message) {
        this.message = message;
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
        if (!(o instanceof ValidateResponse that)) {
            return false;
        }
        return success == that.success
                && Objects.equals(principal, that.principal)
                && Objects.equals(code, that.code)
                && Objects.equals(message, that.message);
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
        return Objects.hash(success, principal, code, message);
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
        return "ValidateResponse[success=" + success
                + ", principal=" + principal
                + ", code=" + code
                + ", message=" + message + "]";
    }
}
