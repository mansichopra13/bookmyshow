package bookmyshow;


public class insertMovie {
	long movieid;
	String moviename ;
	String stars;
	String startdate ;
	String enddate ;
	String slot912;
	String slot1215 ;
	String slot1518;
	String slot1821 ;
	long goldprice;
	long silverprice;
	String imagename;
	String language;
	String category;
	
	public long getMovieid() {
		return movieid;
	}
	public void setMovieid(long movieid) {
		this.movieid = movieid;
	}
	public String getMoviename() {
		return moviename;
	}
	public void setMoviename(String moviename) {
		this.moviename = moviename;
	}
	public String getStars() {
		return stars;
	}
	public void setStars(String stars) {
		this.stars = stars;
	}
	public String getStartdate() {
		return startdate;
	}
	public void setStartdate(String startdate) {
		this.startdate = startdate;
	}
	public String getEnddate() {
		return enddate;
	}
	public void setEnddate(String enddate) {
		this.enddate = enddate;
	}
	public String getSlot912() {
		return slot912;
	}
	public void setSlot912(String slot912) {
		this.slot912 = slot912;
	}
	public String getSlot1215() {
		return slot1215;
	}
	public void setSlot1215(String slot1215) {
		this.slot1215 = slot1215;
	}
	public String getSlot1518() {
		return slot1518;
	}
	public void setSlot1518(String slot1518) {
		this.slot1518 = slot1518;
	}
	public String getSlot1821() {
		return slot1821;
	}
	public void setSlot1821(String slot1821) {
		this.slot1821 = slot1821;
	}
	public long getGoldprice() {
		return goldprice;
	}
	public void setGoldprice(long goldprice) {
		this.goldprice = goldprice;
	}
	public long getSilverprice() {
		return silverprice;
	}
	public void setSilverprice(long silverprice) {
		this.silverprice = silverprice;
	}
	public String getImagename() {
		return imagename;
	}
	public void setImagename(String imagename) {
		this.imagename = imagename;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		return "insertMovie [movieid=" + movieid + ", moviename=" + moviename + ", stars=" + stars + ", startdate="
				+ startdate + ", enddate=" + enddate + ", slot912=" + slot912 + ", slot1215=" + slot1215 + ", slot1518="
				+ slot1518 + ", slot1821=" + slot1821 + ", goldprice=" + goldprice + ", silverprice=" + silverprice
				+ ", imagename=" + imagename + ", language=" + language +  ", category=" + category +"]";
	}
	
	public insertMovie(long movieid, String moviename, String stars, String startdate, String enddate, String slot912,
			String slot1215, String slot1518, String slot1821, long goldprice, long silverprice, String imagename,
			String language,String category) {
		super();
		this.movieid = movieid;
		this.moviename = moviename;
		this.stars = stars;
		this.startdate = startdate;
		this.enddate = enddate;
		this.slot912 = slot912;
		this.slot1215 = slot1215;
		this.slot1518 = slot1518;
		this.slot1821 = slot1821;
		this.goldprice = goldprice;
		this.silverprice = silverprice;
		this.imagename = imagename;
		this.language = language;
		this.category = category;
	}
	
	
}
