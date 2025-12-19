package com.kh.practice.func;

import java.util.Scanner;

public class OperatorPractice {
	
	Scanner sc = new Scanner(System.in);
	
	public void practice1() {
		System.out.print("인원 수 : ");
		int num1 = sc.nextInt();
		
		System.out.print("사탕 개수 : ");
		int num2 = sc.nextInt();
		
		System.out.println("1인당 사탕 개수 " + (num2 / num1));
		System.out.println("남는 사탕 개수  " + (num2 % num1));	
	}
	public void practice2() {
		Scanner sc = new Scanner(System.in);
		System.out.println("이름 : ");
		String name = sc.next();
				
		System.out.println("학년 : ");
		int grade = sc.nextInt();
		
		System.out.println(" 반 : ");
		int classNum = sc.nextInt();
		
		System.out.println("번호 : ");
		int number = sc.nextInt();
		
		System.out.println("성별 : ");
		char gender = sc.next().charAt(0);
		
		System.out.println("성적 : ");
		double Score = sc.nextDouble();
		
		System.out.println(grade + "학년 " + classNum+"반 " + number + "번 " + name + (gender == 'M'? "남학생": "여학생")
		+ gender + "의 성적은" + Score + "이다." );
		
	}
	public void practice3() {
		
		System.out.println("나이 : ");
		int age = sc.nextInt();
		
		String str = age <= 13 ? "어린이" : (age <= 19 ? "청소년" : "성인");
		
		System.out.println(str);
		}
	
	public void practice4() {
	
		System.out.println("국어 : ");
		int kor = sc.nextInt();
		
		System.out.println("영어 : ");
		int eng = sc.nextInt();
		
		System.out.println("수학 : ");
		int math = sc.nextInt();
		
		int sum = kor + eng + math;
		double avg = sum / 3.0;
		System.out.println("합계 : "+sum);
		System.out.println("평균 : "+avg);
		
		System.out.println(
				kor >= 40 && eng >= 40 && math >= 40
				&& avg >= 60.0 ? "합격" : "불합격");	
	}
		public void practice5() {
			System.out.println("주민번호를 입력하세요(-포함) : ");
			String str = sc.next();
			char gender = str.charAt(7); //1,3 남, 2,4여자
			System.out.println(gender == '1' || gender == '3' ? "남자" : "여자" );
				
		}
	
}















