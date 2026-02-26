
public class Goal {
	private String title;
	private boolean complete;
	
	public Goal(String title) {
		if(title==null||title.isBlank()) {
			throw new IllegalArgumentException("title cannot be empty");
		}
		this.title = title;
		this.complete = false;
	}
	//complete완료 처리
	public void complete(){
		if(!complete) {
			this.complete = true;
		}
	}
	public void undoComplete() {
		if(complete) {
			this.complete = false;
		}
	}
	public boolean isComplete() {
		//complete반환
		return complete;
	}
	public String getTitle() {
		return title;
	}
	public String toString() {
		if(complete)
			return "[완료]" + title;
		else
			return "[진행중]" + title;
	}
}
