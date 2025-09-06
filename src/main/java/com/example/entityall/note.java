package com.example.entityall;

public class note {
	
	  private Long id;
	    private String title;
	    private String content;
	    private boolean isPublic; // ture false 
	    private String Stringlinkeoption;
	    private user_db user;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getContent() {
			return content;
		}
		public void setContent(String content) {
			this.content = content;
		}
		public boolean isPublic() {
			return isPublic;
		}
		public void setPublic(boolean isPublic) {
			this.isPublic = isPublic;
		}
		public String getStringlinkeoption() {
			return Stringlinkeoption;
		}
		public void setStringlinkeoption(String stringlinkeoption) {
			Stringlinkeoption = stringlinkeoption;
		}
		public user_db getUser() {
			return user;
		}
		public void setUser(user_db user) {
			this.user = user;
		}
		public note(Long id, String title, String content, boolean isPublic, String stringlinkeoption, user_db user) {
			super();
			this.id = id;
			this.title = title;
			this.content = content;
			this.isPublic = isPublic;
			Stringlinkeoption = stringlinkeoption;
			this.user = user;
		}
		public note() {
			super();
			// TODO Auto-generated constructor stub
		}
		@Override
		public String toString() {
			return "note [id=" + id + ", title=" + title + ", content=" + content + ", isPublic=" + isPublic
					+ ", Stringlinkeoption=" + Stringlinkeoption + ", user=" + user + "]";
		}
	    
	    
	    

}
