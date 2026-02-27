package test09;

public class cytech09 {
	public static void main(String[] args) {
		
		String[] subjects = {"国語", "数学", "理科", "社会"};
		
		int[][] scores = {
				{80, 75, 90, 85},
				{70, 88, 65, 92},
				{60, 73, 70, 78},
				{90, 85, 88, 80},
				{76, 89, 84, 91},
		};
		
		for (int i = 0; i < scores.length; i++) {
			System.out.println("[" + (i + 1) + "人目]");
			
			for (int j = 0; j < scores[i].length; j++) {
				System.out.println(subjects[j] + ":" + scores[i][j] + "点");
			}
		}
	}
}
