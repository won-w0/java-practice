package Helloworld;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import java.io.*;

public class customerManger {

		
	private static List<Customer> cusList = new ArrayList<>();
		
	private static Scanner cin = new Scanner(System.in);
		
	public static void main(String[] args) {
			loadCustomer(); //불러올 데이터는 코드에 맨 위에 작성
			while (true) {
				
				System.out.println("고객관리 프로그램에 오신것을 환영합니다.");
				System.out.println("현재 고객정보 개수:" + cusList.size());
				System.out.println("(C)reate, (R)ead, (U)pdate, (D)elete ,read(A)ll, (E)xport, (Q)uit ");
				System.out.println("위 메뉴중 선택");
				System.out.print("메뉴 : ");
				String menu = cin.nextLine();
				switch (menu.charAt(0)) // 자바는 char타입을 입력받을 수 없다
				{
				case 'C' :
				case 'c' :
				case 'ㅊ' :
					createCustomerData();
					saveCustomer(); //저장할 데이터는 변경되는 지점마다 작성
					break;
				case 'R' :
				case 'r' :
				case 'ㄱ' : 		
					if (cusList.size()==0) {
						System.out.println("조회할 데이터가 없습니다.");
						break;
					}
					readCustomer(searchCustomer());
					saveCustomer();
					break;
				case 'u' :
				case 'U' :
				case 'ㅕ' :
					if (cusList.size()==0) {
						System.out.println("수정할 데이터가 없습니다.");
						break;
					}
					updateCustomer(searchCustomer());
					saveCustomer();
					break;
				case 'd' :
				case 'D' :
				case 'ㅇ' : 
					if (cusList.size()==0) {
						System.out.println("수정할 데이터가 없습니다.");
						break;
					}
					deleteCustomer(searchCustomer());
					saveCustomer();
					break;
				case 'a' :
				case 'A' :
				case 'ㅁ' :
					if (cusList.size()==0) {
						System.out.println("조회할 데이터가 없습니다.");
						break;
					}
					infoCustomer();
					saveCustomer();
					break;
				case 'e' :
				case 'E' :
				case 'ㄷ' :
					if (cusList.size()==0) {
						System.out.println("추출할 데이터가 없습니다.");
						break;
					}
					ExportCustomer();
					break;
				case 'q' :
				case 'Q' :
				case 'ㅂ' :
					System.out.println("시스템을 종료합니다.");
					cin.close();
					System.exit(0);
					saveCustomer();
				default :
					System.out.println("메뉴 : " + menu.charAt(0));
					System.out.println("다시 입력해주세요");
				}
			}
	}


	private static void createCustomerData() {
		String name = null;
		while (true) {
			System.out.print("이름 입력 : ");
			name = cin.nextLine();
			int i = 0;					//반복이 몇번 돌아갔는지 확인
			for (i = 0; i<cusList.size(); i++)
			{
				if (name.equals(cusList.get(i).getName())) { //cusList에 0번 인덱스에서 이름을 가져옴(name이 cusList에 0번째 인덱스의 이름과 같다면 브레이크)
					break;
				}
			}
			if (i==cusList.size()) {
				break;
			}
			System.out.println("중복된 이름입니다. 다른 이름을 입력해주세요.");
		}
		
		System.out.print("나이 입력 : ");
		
		int age = cin.nextInt();
		System.out.print("이메일 입력 : ");
		cin.nextLine();
		String email = cin.nextLine();
		System.out.print("전화 번호 입력 : ");
		String tel = cin.nextLine();
		Customer c1 = new Customer(name, age, email, tel);
		cusList.add(c1);
		System.out.println("고객정보 입력 완료.");	
	}
	
	private static Customer searchCustomer() {
		while (true) {
			System.out.println("조회, 수정 또는 삭제하려는 고객의 이름을 입력하세요");
			System.out.println("메뉴로 돌아가시려면 q를 눌러주세요.");
			System.out.print("이름: ");
			String name = cin.nextLine();
			if (name.charAt(0)=='q' || name.charAt(0)=='Q' || name.charAt(0)=='ㅂ') {
				System.out.println("메뉴로 돌아갑니다.");
				return null;
			}
			for (Customer customer : cusList) {
				if (customer.getName().equals(name)) {	//**입력한 이름이 cusList안에 있다면 입력한 이름이 포함된 리스트르 반환116, 129**
					return customer;
				}
				
			}
			System.out.println("입력한 이름의 해당하는 고객정보가 없습니다. 다시 검색해주세요.");		
		}
	}
	
	private static void readCustomer(Customer customer) {
		if (customer == null)
		{
			return;
		}
	
		System.out.println(customer.getName() + "님의 정보");
		System.out.println("이름 : " + customer.getName());
		System.out.println("나이 : " + customer.getAge());
		System.out.println("이메일 : " + customer.getEmail());
		System.out.println("전화번호 : " + customer.getTel());
		}
	
	private static void updateCustomer(Customer customer) {		//정보 수정시에는 set함수를 불러서 바로 변경할수 있다
		System.out.println(customer.getName() + "님의 고객정보 수정");
		System.out.print("이름(" + customer.getName() + ") : ");
		customer.setName(cin.nextLine());
		System.out.print("나이(" + customer.getAge() + "):");
		customer.setAge(cin.nextInt());
		System.out.print("이메일(" + customer.getEmail() + "):");
		cin.nextLine();
		customer.setEmail(cin.nextLine());
		System.out.print("연락처(" + customer.getTel() + "):");
		customer.setTel(cin.nextLine());
		System.out.println(customer.getName() + "님의 고객정보 수정이 완료되었습니다.");	
	}
	
	private static void deleteCustomer(Customer customer) {
		if (customer == null) {
			return;
		}
		System.out.println("선택하신" + customer.getName() + "님의 데이터를 삭제하시겠습니까?");
		System.out.print("Y/N");
		String sel = cin.nextLine();
		if (sel.charAt(0) == 'y' || sel.charAt(0) == 'Y' || sel.charAt(0) == 'ㅛ') {
			cusList.remove(customer);
			System.out.println("정보 삭제완료");
		}
		else {
			System.out.println("삭제하지 않음을 선택하셨습니다.");
			System.out.println("메인메뉴로 돌아갑니다.");
		}
	}
	
	private static void infoCustomer () {
		for (int i = 0; i < cusList.size(); i++) {
			System.out.println(i+1 + "번째 데이터");
			System.out.println("이름:" + cusList.get(i).getName());
			System.out.println("나이:" + cusList.get(i).getAge());
			System.out.println("이메일:" + cusList.get(i).getEmail());
			System.out.println("연락처:" + cusList.get(i).getTel());
			System.out.println();
		}
	}
	
	//저장된 파일을 불러오는 메서드
	private static void loadCustomer() {
		FileInputStream fis = null;
		ObjectInputStream ois = null;
		try {
			fis = new FileInputStream("cus.data");
			ois = new ObjectInputStream(fis);
			cusList = (List<Customer>)ois.readObject(); //읽어오는 메서드(readObject();)
			System.out.println("저장 파일 로드완료");
		}catch (FileNotFoundException e) {
			System.out.println("파일이 없습니다.");
		}catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		} finally {
			if (ois != null) {
				try {
					ois.close();
				} catch(IOException e) {}
			}
		}
	}
	//파일을 저장해주는 메서드
	private static void saveCustomer() {
		FileOutputStream fos = null;
		ObjectOutputStream oos = null;
		try {
			fos = new FileOutputStream("cus.data");
			oos = new ObjectOutputStream(fos);
			oos.writeObject(cusList);	//저장하는 메서드(writeObject();)
		}
		catch (IOException e) {
		e.printStackTrace();
		}
		finally {
			if (oos != null) {
				try {
					oos.close(); 
				}
				catch (IOException e) {}
				}
		}	
	}





//	//메뉴에서 E입력시 
//	데이터가 없으면 추출할 데이터가 없습니다. 출력
//	데이터가 있다면
//	txt / csv 형식 중 선택할 수 있게 출력
//	선택했다면 해당 파일 혀식으로 데이터 출력
//	데이터 형식은 값,값,값...형식이고 행으로 각 데이터를 구분(csv는 확장자만 설정하면 엑셀파일 생성됨)
//	형식 선택시 잘못된 입력이라면 그대로 다시 메뉴로 돌아갈 수 있게 구현
	
	private static void ExportCustomer() {
		System.out.print("파일 형식 선택 txt / csv");
		String str = cin.nextLine();
		String name = "이름", age = "나이", email = "이메일", Tel = "연락처";
		
		if (str.charAt(0) == 't' || str.charAt(0)== 'ㅅ' || str.charAt(0) == 'T') {
			try
			(FileOutputStream fos = new FileOutputStream("C:\\JAVA\\고객정보관리.txt");) {
				for (int i = 0; i < cusList.size(); i++) {
					fos.write("이름: ".getBytes());
					fos.write(cusList.get(i).getName().getBytes());
					fos.write("\n".getBytes());
					fos.write("나이: ".getBytes());
					fos.write(cusList.get(i).getAge());
					fos.write("\n".getBytes());
					fos.write("이메일: ".getBytes());
					fos.write(cusList.get(i).getEmail().getBytes());
					fos.write("\n".getBytes());
					fos.write("연락처: ".getBytes());
					fos.write(cusList.get(i).getTel().getBytes());
					fos.write("\n".getBytes());
					fos.write("\n".getBytes());
					
					
				}
				
					
				fos.flush();
				
				System.out.println("파일 생성 완료, 파일을 확인하세요.");
			} 
			catch (IOException e) {
				e.printStackTrace();
				
			}
		}
		else {
			try
			(FileOutputStream fos = new FileOutputStream("C:\\JAVA\\고객정보관리1.csv");) {
				for (int i = 0; i < cusList.size(); i++) {
					fos.write("이름: ".getBytes());
					fos.write(cusList.get(i).getName().getBytes());
					fos.write("\n".getBytes());
					fos.write("나이: ".getBytes());
					fos.write(cusList.get(i).getAge());
					fos.write("\n".getBytes());
					fos.write("이메일: ".getBytes());
					fos.write(cusList.get(i).getEmail().getBytes());
					fos.write("\n".getBytes());
					fos.write("연락처: ".getBytes());
					fos.write(cusList.get(i).getTel().getBytes());
					fos.write("\n".getBytes());
					fos.write("\n".getBytes());
					
					
				}
				
					
				fos.flush();
				
				System.out.println("파일 생성 완료, 파일을 확인하세요.");
			} 
			catch (IOException e) {
				e.printStackTrace();
				
			}
		}
		
		
	}
	
	
	
	
	
	
	
	
}




