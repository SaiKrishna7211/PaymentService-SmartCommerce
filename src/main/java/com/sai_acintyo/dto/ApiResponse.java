package com.sai_acintyo.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiResponse<T> {
	
	private boolean success;
	private int statusCode;
	private String msg;
	private T data;
	private Map<String, String> errors;
	private LocalDateTime timestamp;
	
	private ApiResponse(boolean success, int code, String msg, T data, Map<String,String> errors) {
		this.success = success;
		this.statusCode = code;
		this.msg=msg;
		this.data = data;
		this.errors=errors;
		this.timestamp = LocalDateTime.now();
	}
	
	public static <T> ApiResponse<T> success(int code, String msg, T data) {
		return new ApiResponse<>(true,code,msg,data,null);
	}
	
	public static <T> ApiResponse<T> failure(int code,String msg, Map<String,String> errors){
		return new ApiResponse<>(false,code,msg,null,errors);
	}
	
	public static <T> ApiResponse<T> failure(int code,String msg){
		return new ApiResponse<>(false,code,msg,null,null);
	}

	public boolean isSuccess() {
		return success;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public String getMsg() {
		return msg;
	}

	public T getData() {
		return data;
	}

	public Map<String, String> getErrors() {
		return errors;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	
	
}
