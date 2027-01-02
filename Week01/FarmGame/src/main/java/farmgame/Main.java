package farmgame;

import java.util.Scanner;

public class Main {
    public static void whatDoYouDo() {
        System.out.println("==============================");
        System.out.println("[뭘 할 거야?]");
        System.out.println(" 1. 작물 심기\n 2. 작물 수확 및 판매\n 3. 가축 구매\n 4. 생산물 수확 및 판매\n 5. 가축 판매\n 6. 농장 현황\n 7. 다음 날로 이동\n 8. 게임 종료");
        System.out.println("==============================");
        System.out.print("메뉴 선택: ");
    }

    public static void main(String[] args) {
        System.out.println("~~~~~🌾농장 관리 게임 시작🐷~~~~~");
        System.out.println("게임 규칙: 작물을 사고팔고, 가축을 길러서 돈을 벌아보자!");

        Scanner sc = new Scanner(System.in);

        Farm farm = new Farm(sc);
        farm.showFarm();

        //게임 실행 상태-true 저장
        boolean gaming = true;

        while(gaming) {
            //게임 메뉴
            whatDoYouDo();

            // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
            if (!sc.hasNextInt()) {     // 정수가 아니면 true
                System.out.println("숫자를 입력해주세요."); // 경고문
                sc.nextLine();          // 입력된 값을 소비함
                continue;               //현재 반복 중단하고 다음 반복으로 이동
            }

            int menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    farm.plantCrop();
                    break;
                case 2:
                    farm.harvestCrop();
                    break;
                case 3:
                    farm.addAnimal();
                    break;
                case 4:
                    farm.harvestProduct();
                    break;
                case 5:
                    farm.sellAnimal();
                    break;
                case 6:
                    farm.showFarm();
                    break;
                case 7:
                    farm.nextDay();
                    break;
                case 8:
                    System.out.println("⚠️게임을 종료하시겠습니까?");
                    System.out.print("Yes/NO?: ");
                    String yesOrNo = sc.nextLine();

                    if (yesOrNo.equalsIgnoreCase("Yes") || yesOrNo.equalsIgnoreCase("Y")) {
                        System.out.println("게임을 종료합니다.Bye Bye~ 👾");
                        System.out.println("게임 결과: " + farm.getDay()+ "일차 | 최종 보유 자금: " + farm.getMoney() + "원");
                        gaming = false;
                    } else if (yesOrNo.equalsIgnoreCase("No") || yesOrNo.equalsIgnoreCase("N")) {
                        System.out.println("게임을 계속합니다.🤣");
                    } else {
                        System.out.println("잘못 입력했습니다. 메인으로 돌아갑니다.");
                    }
                    break;
                default:
                    System.out.println("잘못된 메뉴 번호 입니다. 다시 선택해 주세요.");
                    break;
            }
        }
        sc.close();
    }
}