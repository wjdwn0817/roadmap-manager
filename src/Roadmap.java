import java.util.ArrayList;

public class Roadmap {
	private String title;
	private ArrayList<Goal> goals = new ArrayList<>();
	
	public Roadmap(String title) {
		this.title = title;
	}
	public String getTitle() {
		return title;
	}
	//목표추가
	public void addGoal(Goal goal) {
		if(goal == null)
			throw new IllegalArgumentException("goal cannot be null");
		
		goals.add(goal);
	}
	//목표 목록 보기
	public void printGoals() {
		for(int i = 0; i < goals.size();i++) {
			System.out.println(i + ". " + goals.get(i));
		}
	}
	//특정 목표 완료 처리
	public void completeGoal(int index) {
		if(index < 0 || index >= goals.size()) {
			throw new IndexOutOfBoundsException();
		}
		
		goals.get(index).complete();
	}
	//진행률 계산 (완료된Goal수/전체 Goal수)
	public double getProgress() {
		int completed = 0;
		for(Goal g : goals) {
			if(g.isComplete()) {
				completed++;
			}
		}
		
		if(goals.isEmpty())
			return 0;
		
		return (double) completed/goals.size()*100;
	}
	public String toString() {
		return "[Roadmap]" + title;
	}
}
