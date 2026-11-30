package day21;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FileEx01 {

	public static void main(String[] args) {
//		writer읽어 map에 저장
//		명단출력, 합계 평균 출력
//		점수가 80정 이상인 학생 명단 출력 + 인원수 포함
		Map<String, Integer> student = new HashMap<>();
		try {
			BufferedReader br = new BufferedReader(new FileReader("writer.txt"));
			do {
				String line = br.readLine();
				if (line == null)
					break;
				String onePerson[] = line.split(",");
				student.put(onePerson[0], Integer.parseInt(onePerson[1]));
			} while (true);

			System.out.print("명단 : " + student.keySet());
			int sum = 0;
			for (String i : student.keySet()) {
				sum += student.get(i);
			}
			System.out.println();
			System.out.println("합계 : " + sum + ", 평균 : " + (double) sum / student.size());
			
			System.out.print("80점 이상 명단 : ");
			student.keySet().stream().filter(n->student.get(n)>=80).forEach(n->System.out.print(n+" "));
			Map<String, Integer>result = student.entrySet().stream().filter(n -> n.getValue()>=80).collect(Collectors.toMap(k->k.getKey(), v->v.getValue()));
			System.out.println();
			System.out.println(result);
			System.out.print("80점 이상 인원 : ");
			long list = student.keySet().stream().filter(n->student.get(n)>=80).count();
			System.out.println(list+"명");
			br.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
