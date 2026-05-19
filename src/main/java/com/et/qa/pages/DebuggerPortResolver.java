package com.et.qa.pages;

public final class DebuggerPortResolver {
	

	private DebuggerPortResolver() {
	}

	public static Integer resolvePort(DebugUser user) {
		if (user == null)
			return null;
		switch (user) {
		case ADMIN_ISAIAH:
			return 9225; // Isaiah
		case USER_JONI:
			return 9226; // Joni
		default:
			return null;
		}
	}

}
