import java.util.ArrayList;

public class Manager {
	private ArrayList<Roadmap> roadmaps = new ArrayList<>();
	public void addRoadmap(Roadmap roadmap) {
		roadmaps.add(roadmap);//로드맵 추가
	}
	public void printRoadmaps() {
		for(int i=0;i<roadmaps.size();i++)
			System.out.println(i + ". " + roadmaps.get(i));
	}
	public Roadmap getRoadmap(int index) {
		if(index>=0 && index<roadmaps.size())
			return roadmaps.get(index);//roamap객체안에 들어있음
		else
			return null;
	}
	public void removeRoadmap(int index) {
		if(index>=0 && index<roadmaps.size())
			roadmaps.remove(index);//index를 기준으로 삭제
	}
	public int getRoadmapCount() {
		return roadmaps.size();//arraylist 개수 알려주는 기능
	}
}
