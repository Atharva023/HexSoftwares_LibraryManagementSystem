package Library;

public class Member {
	
	private int memberID ;
	private String name ;
	
	public Member (int memberID,String name) {
		
		this.memberID = memberID;
		this.name = name ;
	}
	
	public int getMemberId() {return memberID;}
	public String getName() {return name ;}
	
	@Override
	public String toString() {
		
		return "Member{" +
				"ID=" + memberID +
				",Name='" + name + '\'' + 
				'}' ;
	}

}
