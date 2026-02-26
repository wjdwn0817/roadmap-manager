import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Manager manager = new Manager();//manager 생성
		Scanner sc = new Scanner(System.in);//scanner 생성
		
		while(true) {
			System.out.println("1번 : 로드맵 추가\n2번 : 로드맵 출력\n3번 : 로드맵 삭제\n4번 : 로드맵 선택\n0번 : 종료");
			int menu = sc.nextInt();
			sc.nextLine();//엔터 제거용

			if(menu==1) {
				System.out.print("로드맵 이름 입력: ");
				String n = sc.nextLine();
				
				Roadmap roadmap = new Roadmap(n);
				manager.addRoadmap(roadmap);
			}
			else if(menu==2) {
				manager.printRoadmaps();
			}
			else if(menu==3) {
				manager.printRoadmaps();
				
				System.out.print("삭제할 번호 입력: ");
				int index = sc.nextInt();
				sc.nextLine();
				
				manager.removeRoadmap(index);
			}
			else if(menu==4) {
				manager.printRoadmaps();
				
				System.out.print("선택할 번호 입력: ");
				int index = sc.nextInt();
				sc.nextLine();
				
				Roadmap selected = manager.getRoadmap(index);
				
				if(selected!=null) {
					System.out.println("1. 목표 추가");
					System.out.println("2. 목표 보기");
					int sub = sc.nextInt();
					sc.nextLine();
					
					if(sub==1) {
						System.out.print("목표 이름 입력: ");
						String goalTitle = sc.nextLine();
						
						Goal goal = new Goal(goalTitle);
						selected.addGoal(goal);
					}
					else if(sub == 2) {
						selected.printGoals();
					}
				}
				else
					System.out.println("잘못된 번호입니다.");
			}
			else if(menu==0)
				break;
		}
			//로드맵추가, 출력, 삭제, 선택
		sc.close();

	}

}
