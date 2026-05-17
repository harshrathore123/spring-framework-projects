package com.springcore.standalone.collections.revision;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Family {
	private List<String> familyMemberName;
	private Map<String,Integer> familyMemberAge;
	private Properties familyDetail;
	public List<String> getFamilyMemberName() {
		return familyMemberName;
	}
	public void setFamilyMemberName(List<String> familyMemberName) {
		this.familyMemberName = familyMemberName;
	}
	public Map<String, Integer> getFamilyMemberAge() {
		return familyMemberAge;
	}
	public void setFamilyMemberAge(Map<String, Integer> familyMemberAge) {
		this.familyMemberAge = familyMemberAge;
	}
	public Properties getFamilyDetail() {
		return familyDetail;
	}
	public void setFamilyDetail(Properties familyDetail) {
		this.familyDetail = familyDetail;
	}
	@Override
	public String toString() {
		return "Family [familyMemberName=" + familyMemberName + ", familyMemberAge=" + familyMemberAge
				+ ", familyDetail=" + familyDetail + "]";
	}
	
	
}
