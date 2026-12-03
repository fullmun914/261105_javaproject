package buy_High_Cell_Low;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainController {
	Map<String, String> memberList = new HashMap<>();
	Map<String, Integer> recordList = new HashMap<>();
	private int record;
	private String id, passwd;

//	로고출력
	public void locoPrn() {
		System.out.println();
		System.out.println("+------------------------------------------------+");
		System.out.println("|                                                |");
		System.out.println("|              BUY HIGH, SELL LOW                |");
		System.out.println("|                                                |");
		System.out.println("|               당신의 운을 믿으시나요?                 |");
		System.out.println("|                                                |");
		System.out.println("+------------------------------------------------+");
		System.out.println();
	}

//	공통된 파일 경로 저장
	public File filePath() {
		File file = new File("D:\\AWeb_281102_kym\\java_workspace\\javaProject\\src\\buy_High_Cell_Low");
		return file;
	}

//	로그인 파일 읽기
	public void scanMember() throws IOException {
		File file = new File(filePath(), File.separator + "member.txt");
		BufferedReader br = new BufferedReader(new FileReader(file));
		while (true) {
			String line = br.readLine();
			if (line == null) {
				break;
			}
			String[] idInfo = line.split(", ");
			id = idInfo[0].replace("id : ", "");
			passwd = idInfo[1].replace("password : ", "");
			memberList.put(id, passwd);
		}
		br.close();
	}

//	랭크 파일 읽기
	public void scanRank() throws IOException {
		File file = new File(filePath(), File.separator + "record.txt");
		BufferedReader br = new BufferedReader(new FileReader(file));
		while (true) {
			String line = br.readLine();
			if (line == null) {
				break;
			}
			String[] idInfo = line.split(", ");
			id = idInfo[0].replace("id : ", "");
			record = Integer.parseInt(idInfo[1].replace("record : ", "").replace("원", ""));
			recordList.put(id, record);
		
		}
		br.close();
	}

//	로그인 파일 읽기
	public void writeMember(String id, String passwd) throws IOException {
		File file = new File(filePath(), File.separator + "member.txt");
		BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
		String data = "\nid : " + id + ", password : " + passwd; // 쓸 데이터
		bw.write(data);

		bw.close();
	}

//	랭크 파일 쓰기
	public void writeRank(String id, int record) throws IOException {
		File file = new File(filePath(), File.separator + "record.txt");
		BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
		String data = "\nid : " + id + ", record " + record; // 쓸 데이터
		bw.write(data);

		bw.close();
	}

//	회원가입
	public void join(Scanner s) throws IOException {
		scanMember();
		System.out.println("--------------JOIN--------------");
		while (true) {
			System.out.print("ID : ");
			id = s.next();
			boolean pass = memberList.containsKey(id);
			if (pass) {
				System.out.println("이미 있는 ID입니다. 다시 입력하세요");
			} else
				break;
		}
		System.out.print("PASSWORD : ");
		passwd = s.next();
		memberList.put(id, passwd);
		writeMember(id, passwd);
	}

//	로그인
	public String login(Scanner s) throws IOException {
		scanMember();
		System.out.println("--------------Login--------------");
		while (true) {
			System.out.print("ID : ");
			id = s.next();
			boolean pass = memberList.containsKey(id);
			if (!pass) {
				System.out.println("존재하지 않는 아이디입니다. 다시 입력하세요.");
			} else
				break;
		}
		while (true) {
			System.out.print("PASSWORD : ");
			passwd = s.next();
			if (!memberList.get(id).equals(passwd)) {
				System.out.println("비밀번호가 맞지 않습니다. 다시 입력하세요.");
			} else {
				System.out.println("로그인 성공!\n");
				break;
			}
		}
		return id;
	}

//	게임 주의사항 및 규칙
	public void rule() {
		int i = 1;
		System.out.println("----------------------------RULE----------------------------");
		System.out.println(i++ + ". 실제 투자 종목과 이름만 유사할 뿐 관계가 일절 없습니다.");
		System.out.println(i++ + ". 투자할 수 있는 종목은 코인 3개, 주식 3개, 저축 1개로 총 7개의 상품이 있습니다.");
		System.out.println(i++ + ". 상승과 하락은 랜덤으로 책정됩니다.");
		System.out.println(i++ + ". 파산 시 게임은 바로 종료됩니다.");
		System.out.println(i++ + ". 예금해놓은 돈이 있을 시 종료되지 않고 만기 될 때까지 쉽니다.");
		System.out.println(i++ + ". 주식 회사는 5퍼센트 확률로 부도날 수 있습니다.");
		System.out.println(i++ + ". 코인 회사는 10퍼센트 확률로 상장폐지될 수 있습니다.");
		System.out.println(i++ + ". 적금은 처음 입금하고 3분기가 지나야 만기되어 만기 전까지 돈을 입출금할 수 없습니다.");
		System.out.println(i++ + ". 적금은 18분기부터는 진행할 수 없습니다.");
		System.out.println();
	}

	public void rank() throws IOException {
		scanRank();
		String strId[][] = new String[recordList.size()][2];
		int index = 0;
		for(String i : recordList.keySet()) {
			strId[index][0] = recordList.get(i).toString();
			strId[index][1] = i;
			index++;
		}
		for(int i=0;i<index;i++) {
			for(int j=i+1;j<index;j++) {
				if(Integer.parseInt(strId[i][0])<Integer.parseInt(strId[j][0])) {
					String stor[] = strId[i];
					strId[i]=strId[j];
					strId[j] = stor;
				}
			}
		}
		for(int i=1; i<=10&&i<=strId.length; i++) {
			System.out.println(i+"등 >> id : "+strId[i-1][1]+", record : "+strId[i-1][0]+"원");
		}
		
	}

}
