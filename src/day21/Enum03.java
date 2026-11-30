package day21;

enum DocumentStatus{
	DRAFT{
		@Override
		public String getMessage() {
			return "문서가 초안 상태입니다. 수정이 가능합니다.";
					}
	},
	IN_REVIEW {
		@Override
		public String getMessage() {
			return"문서가 검토 중입니다. 수정이 불가능합니다.";
		}
	},
	APPROVED {
		@Override
		public String getMessage() {
			return "문서가 승인 되었습니다.";
		}
	},
	REJECTED {
		@Override
		public String getMessage() {
			return "문서가 반려되었습니다. 다시 요청해주세요";
		}
	};
	
//	상태마다 리턴할 메세지 추상으로 구현
	public abstract String getMessage();
	
// 멤버변수가 있다면 생성자 필수
}

class Document{
	private String title;
	private DocumentStatus status;
	
	public Document(String title, DocumentStatus status) {
		this.title = title;
		this.status = status;
	}

	public void print() {
		System.out.println("["+title+"] 상태 : "+status);
		System.out.println("-> "+status.getMessage());
	}
	
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public DocumentStatus getStatus() {
		return status;
	}

	public void setStatus(DocumentStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Document [title=" + title + ", status=" + status + "]";
	}
	
	
}

public class Enum03 {

	public static void main(String[] args) {
		Document d = new Document("기획안",DocumentStatus.DRAFT);
		d.print();
		
		d.setStatus(DocumentStatus.APPROVED);
		d.print();
		
		d.setStatus(DocumentStatus.IN_REVIEW);
		d.print();
		
		d.setStatus(DocumentStatus.REJECTED);
		d.print();
	}

}
