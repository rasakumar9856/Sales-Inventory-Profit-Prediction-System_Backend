package com.example.demo;

public class RegisterRequest {
	 private String username;
	    private String password;
	    private String confirmPassword;
	    
	    private void validatePasswords(String password, String confirmPassword) {
	        if (!password.equals(confirmPassword)) {
	            throw new RuntimeException("Passwords do not match");
	        }
	    }
	    
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getConfirmPassword() {
			return confirmPassword;
		}
		public void setConfirmPassword(String confirmPassword) {
			this.confirmPassword = confirmPassword;
		}
	    
	    
}
