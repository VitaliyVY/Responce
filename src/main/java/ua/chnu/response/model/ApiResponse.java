package ua.chnu.response.model;

public final class ApiResponse<T> {
    private final int statusCode;
    private final boolean success;
    private final String errorMessage;
    private final T data;

    private ApiResponse(int statusCode, boolean success, String errorMessage, T data) {
        this.statusCode = statusCode;
        this.success = success;
        this.errorMessage = errorMessage;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(int statusCode, T data) {
        return new ApiResponse<>(statusCode, true, null, data);
    }

    public static <T> ApiResponse<T> failure(int statusCode, String errorMessage, T data) {
        return new ApiResponse<>(statusCode, false, errorMessage, data);
    }

    public int getStatusCode() {
        return statusCode;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public T getData() {
        return data;
    }
}
