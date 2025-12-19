package com.kh.practice.func;

import java.util.Scanner;

public class VariablePractice2 {

	public void Practice1() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("이름 : ");
		String name = sc.next();
		
		System.out.println("성별 : ");
		char gender = sc.next().charAt(0);
		
		System.out.println("나이 : ");
		int age = sc.nextInt();
		
		System.out.println("키 : ");
		double height = sc.nextDouble();
		
		System.out.println("키 "+height+"cm인 "+age+ "살 "+ gender+"자 "+name+"님 반갑습니다 ^^");
		}
		
	public void practice() {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("첫 번째 정수");
			System.out.println("두 번째 정수");
			System.out.println("더하기 : 237");
			System.out.println();
			System.out.println();
			System.out.println();
			
		}
		public void practice4() {
			Scanner sc = new Scanner(System.in);
			System.out.print("문자열을 입력 : ");
			String str = sc.next(); // apple
			
			System.out.println("첫 번째 문자 : "+str.charAt(0));
			System.out.println("두 번째 문자 : "+str.charAt(1));
			System.out.println("세 번째 문자 : "+str.charAt(2));
			
		}	
		
		public void practice5() {
			Scanner sc = new Scanner(System.in);
		
			System.out.print("국 : ");
			double kor = sc.nextDouble();
			
			System.out.print("영 : ");
			double eng = sc.nextDouble();
					
			System.out.print("수 : ");
			double math = sc.nextDouble();
			
			int total = (int)(kor + eng + math);
			int avg = total / 3;
			System.out.println("총점 : " + total);
			System.out.println("평균 : " + avg);
		
		}
}
		
		
		
		
		
		
		
		
		
		
