package farmgame;

import java.util.Scanner;

public class Farm {
    private int money;          //현재 자금
    private int day;            //현재 날짜
    private Crop[] fields;      //텃밭 공간
    private Animal[] barns;     //축사 공간
    private Scanner sc;

    // 생성자
    // 클래스명[] 변수명 = new 클래스명[배열크기];
    public Farm(Scanner sc) {
        this.money = 3000;
        this.day = 1;
        this.fields = new Crop[5];
        this.barns = new Animal[3];
        this.sc = sc;
    }

    //getter
    public int getMoney() {
        return money;
    }

    public int getDay() {
        return day;
    }

    /// //////////////////기능 만들기//////////////////////////
    //6-1. 텃밭 현황
    private void showFields() {
        System.out.println("[텃밭 현황]");

        for (int i = 0; i < fields.length; i++) {
            if (fields[i] == null) {
                System.out.println((i + 1) + "번: 비어 있음");
            } else {
                String cropName = fields[i].getName();
                int progress = fields[i].getGrowthProgress();
                int period = fields[i].getGrowthPeriod();

                if (progress == period) {
                    System.out.println((i + 1) + "번: " + cropName + "(" + progress + "/" + period + "일, 수확 가능!)");
                } else {
                    System.out.println((i + 1) + "번: " + cropName + "(" + progress + "/" + period + "일)");
                }
            }
        }
    }

    //6-2. 축사 현황
    private void showBarns() {
        System.out.println("[축사 현황]");

        for (int i = 0; i < barns.length; i++) {
            if (barns[i] == null) {
                System.out.println((i + 1) + "번: 비어 있음");
            } else {
                String animalName = barns[i].getName();
                String productName = barns[i].getProductName();
                int period = barns[i].getProductionPeriod();

                //지금 검사하는 축사에 어떤 가축이 존재하는지 종류 확인
                if (barns[i] instanceof Chicken) {           //닭
                    Chicken chicken = (Chicken) barns[i];       //chicken으로 Chicken 클래스의 메소드 사용 가능
                    if (chicken.getEggCount() >= period) {
                        System.out.println((i + 1) + "번: " + animalName + "(" + productName + chicken.getEggCount() + "개, 수확 가능!)");
                    } else {
                        System.out.println((i + 1) + "번: " + animalName + "(" + productName + chicken.getEggCount() + "개)");
                    }
                } else if (barns[i] instanceof Cow) {        //소
                    Cow cow = (Cow) barns[i];                   //cow로 Cow 클래스의 메소드 사용 가능
                    if (cow.getMilkProgress() == period) {
                        System.out.println((i + 1) + "번: " + animalName + "(" + productName + cow.getMilkProgress() + "/" + period + "일, 수확 가능!)");
                    } else {
                        System.out.println((i + 1) + "번: " + animalName + "(" + productName + cow.getMilkProgress() + "/" + period + "일)");
                    }
                } else if (barns[i] instanceof Sheep) {      //양
                    Sheep sheep = (Sheep) barns[i];             //sheep로 Sheep 클래스의 메소드 사용 가능
                    if (sheep.getWoolLength() >= period) {
                        System.out.println((i + 1) + "번: " + animalName + "(" + productName + sheep.getWoolLength() + "cm, 수확 가능!)");
                    } else {
                        System.out.println((i + 1) + "번: " + animalName + "(" + productName + sheep.getWoolLength() + "cm)");
                    }
                }
            }
        }
    }

    //6. 농장 현황
    public void showFarm() {
        System.out.println("========== " + day + "일차 ==========");

        showFields();
        System.out.println(" ");
        showBarns();
        System.out.println(" ");

        System.out.println("현재 자금: " + money + "원");
        System.out.println("=========================");
    }

    //작물 가격표 + 현재 자금
    private void showCropPrice() {
        System.out.println("========== 작물 가격표 ==========");
        System.out.println("1. [양배추] 구매 가격: 500원 | 성장 기간: 2일 | 수확 가격: 800원");
        System.out.println("2. [토마토] 구매 가격: 800원 | 성장 기간: 3일 | 수확 가격: 1500원");
        System.out.println("3. [당근] 구매 가격: 1000원 | 성장 기간: 4일 | 수확 가격: 2100원");
        System.out.println("4. [감자] 구매 가격: 1500원 | 성장 기간: 5일 | 수확 가격: 3500원");
        System.out.println("5. [옥수수] 구매 가격: 2000원 | 성장 기간: 6일 | 수확 가격: 5500원");
        System.out.println(" ");
        System.out.println("현재 자금: " + money + "원");
        System.out.println("취소는 0을 눌러주세요.");
        System.out.println("==============================");
    }

    //가축 가격표 + 현재 자금
    private void showAnimalPrice() {
        System.out.println("========== 가축 가격표 ==========");
        System.out.println("1. [닭] 구매 가격: 2000원 | 생산 주기: 1일 | 생산물 가격: 200원/개  | 가축 판매 가격: 1500원");
        System.out.println("2. [소] 구매 가격: 5000원 | 생산 주기: 2일 | 생산물 가격: 1000원   | 가축 판매 가격: 4000원");
        System.out.println("3. [양] 구매 가격: 4000원 | 생산 주기: 3일 | 생산물 가격: 500원/cm | 가축 판매 가격: 3000원");
        System.out.println(" ");
        System.out.println("현재 자금: " + money + "원");
        System.out.println("취소는 0을 눌러주세요.");
        System.out.println("==============================");
    }

    //1. 작물 심기
    public void plantCrop() {
        System.out.println("=========================");
        System.out.println("[🧑🏻‍🌾작물 심기]");
        //텃밭 번호 선택
        System.out.println("작물을 심기 전, 심을 텃밭을 골라주세요.");
        showFields();

        System.out.println("=========================");
        System.out.print("텃밭 번호 선택: ");

        // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
        if (!sc.hasNextInt()) {     // 정수가 아니면 true
            System.out.println("숫자를 입력해주세요."); // 경고문
            sc.nextLine();          // 입력된 값을 소비함
            return;                 //메인으로 돌아감
        }

        int whichFields = sc.nextInt();
        sc.nextLine();

        if (whichFields > 5 || whichFields < 1) {       //잘못된 번호
            System.out.println("잘못된 번호를 골랐습니다. 메인으로 돌아갑니다.");
            return;
        } else {
            if (fields[whichFields - 1] != null) {      //안 비어있는 텃밭
                System.out.println("이미 작물이 심어져 있습니다. 메인으로 돌아갑니다.");
                return;
            } else {                                    //비어있는 텃밭 >> 심을 작물 번호 선택
                System.out.println("텃밭에 심을 작물을 골라주세요.");
                showCropPrice();                        //작물 가격표 보여주기

                System.out.print("작물 번호 선택: ");

                // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
                if (!sc.hasNextInt()) {     // 정수가 아니면 true
                    System.out.println("숫자를 입력해주세요."); // 경고문
                    sc.nextLine();          // 입력된 값을 소비함
                    return;                 //메인으로 돌아감
                }

                int whatCrop = sc.nextInt();
                sc.nextLine();

                Crop selectedCrop;

                //선택한 작물 번호 시, 만들 작물 객체 (잘못된 번호는 취소)
                switch (whatCrop) {
                    case 1:
                        selectedCrop = new Crop("양배추", 500, 2, 800);
                        break;
                    case 2:
                        selectedCrop = new Crop("토마토", 800, 3, 1500);
                        break;
                    case 3:
                        selectedCrop = new Crop("당근", 1000, 4, 2100);
                        break;
                    case 4:
                        selectedCrop = new Crop("감자", 1500, 5, 3500);
                        break;
                    case 5:
                        selectedCrop = new Crop("옥수수", 2000, 6, 5500);
                        break;
                    case 0:
                        System.out.println("취소를 눌렀습니다. 메인으로 돌아갑니다.");
                    default:
                        System.out.println("잘못된 번호를 골랐습니다. 메인으로 돌아갑니다.");
                        return;
                }

                //자금 확인
                if (money < selectedCrop.getPurchasePrice()) {
                    System.out.println("돈이 부족합니다. 메인으로 돌아갑니다.");
                    return;
                } else {        //자금이 있으면 텃밭에 작물 심고, 자금 수정
                    fields[whichFields - 1] = selectedCrop;
                    money = money - selectedCrop.getPurchasePrice();
                    System.out.println(whichFields + "번 텃밭에 " + selectedCrop.getName() + "을(를) 심었습니다!");
                    System.out.println("현재 남은 자금: " + money + "원");
                    System.out.println("=========================");
                }
            }
        }
    }

    //7. 다음 날로 이동
    public void nextDay() {
        //날짜 증가
        day = day + 1;

        //작물 성장: 작물이 있는 텃밭은 성장 정도를 1 증가(빈 텃밭 무시)
        for (int i = 0; i < 5; i++) {
            if (fields[i] != null) {
                fields[i].setGrowthProgress(fields[i].getGrowthProgress() + 1);
            }
        }

        //가축 성장: 가축이 있는 축사는 생산 정도를 1 증가(빈 축사 무시)
        for (int i = 0; i < 3; i++) {
            if (barns[i] != null) {
                if (barns[i] instanceof Chicken) {
                    Chicken chicken = (Chicken) barns[i];
                    chicken.setEggCount(chicken.getEggCount() + 1);
                } else if (barns[i] instanceof Cow) {
                    Cow cow = (Cow) barns[i];
                    cow.setMilkProgress(cow.getMilkProgress() + 1);
                } else if (barns[i] instanceof Sheep) {
                    Sheep sheep = (Sheep) barns[i];
                    sheep.setWoolLength(sheep.getWoolLength() + 1);
                }
            }
        }

        //농장 현황
        System.out.println("⏭️다음 날로 넘어갑니다");
        showFarm();

    }

    //2. 작물 수확 및 판매
    public void harvestCrop() {
        System.out.println("=========================");
        System.out.println("[🧮작물 수확 및 판매]");
        //텃밭 번호 선택
        System.out.println("작물 수확 전, 수확할 텃밭을 골라주세요.");
        showFields();
        showCropPrice();
        System.out.println("=========================");

        System.out.print("텃밭 번호 선택: ");

        // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
        if (!sc.hasNextInt()) {     // 정수가 아니면 true
            System.out.println("숫자를 입력해주세요."); // 경고문
            sc.nextLine();          // 입력된 값을 소비함
            return;                 //메인으로 돌아감
        }

        int whichFields = sc.nextInt();
        sc.nextLine();

        if (whichFields > 5 || whichFields < 1) {       //잘못된 번호
            System.out.println("잘못된 번호를 골랐습니다. 메인으로 돌아갑니다.");
            return;
        } else if (whichFields == 0) {
            System.out.println("취소를 눌렀습니다. 메인으로 돌아갑니다.");
            return;
        } else {
            if (fields[whichFields - 1] == null) {      //비어있는 텃밭
                System.out.println("빈 텃밭입니다. 메인으로 돌아갑니다.");
                return;
            } else {                                    //안 비어있는 텃밭 >> 작물 성장 확인
                //성장 완료
                if (fields[whichFields - 1].getGrowthProgress() == fields[whichFields - 1].getGrowthPeriod()) {
                    System.out.println("🪏"+ fields[whichFields - 1].getName() + "을 수확합니다.");
                    money = money + fields[whichFields - 1].getHarvestPrice();
                    fields[whichFields - 1] = null;
                    System.out.println("현재 남은 자금: " + money + "원");
                    System.out.println("=========================");

                } else {    //성장 덜 함
                    System.out.println("⚠️" + fields[whichFields - 1].getName() + "이 다 자라지 않았습니다. 진짜 수확하시겠습니까?");
                    System.out.print("Yes/NO?: ");
                    String yesOrNo = sc.nextLine();

                    if (yesOrNo.equalsIgnoreCase("Yes") || yesOrNo.equalsIgnoreCase("Y")) {
                        System.out.println("🪏"+fields[whichFields - 1].getName()+"을 수확합니다.");
                        System.out.println("덜 자란 작물이라 돈을 못 받았습니다.");
                        fields[whichFields - 1] = null;
                        System.out.println("현재 남은 자금: " + money + "원");
                        System.out.println("=========================");
                    } else if (yesOrNo.equalsIgnoreCase("No") || yesOrNo.equalsIgnoreCase("N")) {
                        System.out.println("작물 수확을 취소합니다.");
                        return;
                    } else {
                        System.out.println("잘못 입력했습니다. 메인으로 돌아갑니다.");
                        return;
                    }

                }
            }
        }
    }

    //3. 가축 추가
    public void addAnimal() {
        System.out.println("=========================");
        System.out.println("[🚜가축 구매]");
        //축사 번호 선택
        System.out.println("가축을 구매하기 전, 축사를 골라주세요.");
        showBarns();
        System.out.println("=========================");

        System.out.print("축사 번호 선택: ");

        // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
        if (!sc.hasNextInt()) {     // 정수가 아니면 true
            System.out.println("숫자를 입력해주세요."); // 경고문
            sc.nextLine();          // 입력된 값을 소비함
            return;                 //메인으로 돌아감
        }

        int whichBarn = sc.nextInt();
        sc.nextLine();

        if (whichBarn > 3 || whichBarn < 1) {       //잘못된 번호
            System.out.println("잘못된 번호를 골랐습니다. 메인으로 돌아갑니다.");
            return;
        } else if(whichBarn == 0) {
            System.out.println("취소를 눌렀습니다. 메인으로 돌아갑니다.");
            return;
        } else {
            if (barns[whichBarn - 1] != null) {       //안 비어있는 축사
                System.out.println("이미 가축이 살고 있습니다. 메인으로 돌아갑니다.");
                return;
            } else {                                    //비어있는 축사 >> 키울 가축 번호 선택
                System.out.println("축사에 키울 가축을 골라주세요.");
                showAnimalPrice();                      //가축 가격표 보여주기

                System.out.print("가축 번호 선택: ");

                // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
                if (!sc.hasNextInt()) {     // 정수가 아니면 true
                    System.out.println("숫자를 입력해주세요."); // 경고문
                    sc.nextLine();          // 입력된 값을 소비함
                    return;                 //메인으로 돌아감
                }

                int whatAnimal = sc.nextInt();
                sc.nextLine();

                Animal selectedAnimal;

                //선택한 가축 번호 시, 데려올 가축 객체 (잘못된 번호는 취소)
                switch (whatAnimal) {
                    case 1:
                        selectedAnimal = new Chicken();     //업캐스
                        break;
                    case 2:
                        selectedAnimal = new Cow();
                        break;
                    case 3:
                        selectedAnimal = new Sheep();
                        break;
                    case 0:
                        System.out.println("취소를 눌렀습니다. 메인으로 돌아갑니다.");
                        return;
                    default:
                        System.out.println("잘못된 번호를 골랐습니다. 메인으로 돌아갑니다.");
                        return;
                }

                //자금 확인
                if (money < selectedAnimal.getPurchasePrice()) {
                    System.out.println("돈이 부족합니다. 메인으로 돌아갑니다.");
                    return;
                } else {        //자금이 있으면 축사에 가축 키우고, 자금 수정
                    barns[whichBarn - 1] = selectedAnimal;
                    money = money - selectedAnimal.getPurchasePrice();
                    System.out.println(whichBarn + "번 축사에 " + selectedAnimal.getName() + "을(를) 데려왔습니다!");
                    System.out.println("현재 남은 자금: " + money + "원");
                    System.out.println("=========================");
                }
            }
        }
    }

    //4. 생산물 수확 및 판매
    public void harvestProduct() {
        System.out.println("=========================");
        System.out.println("[🧮생산물 수확 및 판매]");
        //축사 번호 선택
        System.out.println("생산물 판매 전, 생산물을 수확할 축사를 골라주세요.");
        showBarns();
        showAnimalPrice();
        System.out.println("=========================");

        System.out.print("축사 번호 선택: ");

        // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
        if (!sc.hasNextInt()) {     // 정수가 아니면 true
            System.out.println("숫자를 입력해주세요."); // 경고문
            sc.nextLine();          // 입력된 값을 소비함
            return;                 //메인으로 돌아감
        }

        int whichBarns = sc.nextInt();
        sc.nextLine();

        if (whichBarns > 3 || whichBarns < 1) {       //잘못된 번호
            System.out.println("잘못된 번호를 골랐습니다. 메인으로 돌아갑니다.");
            return;
        } else if (whichBarns == 0) {
            System.out.println("취소를 눌렀습니다. 메인으로 돌아갑니다.");
            return;
        } else {
            if (barns[whichBarns - 1] == null) {      //비어있는 축사
                System.out.println("빈 축사입니다. 메인으로 돌아갑니다.");
                return;
            } else {                                    //안 비어있는 축사 >> 생산물 생산 정도 확인
                //축사에 있는 가축 종류 확인
                if(barns[whichBarns - 1] instanceof Chicken) {          //닭
                    Chicken chicken = (Chicken) barns[whichBarns - 1];
                    //생산 완료
                    if (chicken.getEggCount() > 0) {
                        System.out.println("🥚달걀을 수확합니다.");
                        money = money + (chicken.getProductPrice() * chicken.getEggCount());
                        chicken.setEggCount(0);
                        System.out.println("현재 남은 자금: " + money + "원");
                        System.out.println("=========================");

                    } else {    //생산물 없음
                        System.out.println("생산물이 없습니다. 메인으로 돌아갑니다.");
                        return;
                    }
                } else if (barns[whichBarns - 1] instanceof Cow) {      //소
                    Cow cow = (Cow) barns[whichBarns - 1];
                    //생산 완료
                    if (cow.getMilkProgress() == cow.getProductionPeriod()) {
                        System.out.println("🍼우유를 수확합니다.");
                        money = money + cow.getProductPrice();
                        cow.setMilkProgress(0);
                        System.out.println("현재 남은 자금: " + money + "원");
                        System.out.println("=========================");

                    } else {    //생산물 없음
                        System.out.println("⚠️우유 양이 부족합니다. 진짜 수확하시겠습니까?");
                        System.out.print("Yes/NO?: ");
                        String yesOrNo = sc.nextLine();

                        if (yesOrNo.equalsIgnoreCase("Yes") || yesOrNo.equalsIgnoreCase("Y")) {
                            System.out.println("🍼우유를 수확합니다.");
                            System.out.println("양이 부족해서 돈을 못 받았습니다.");
                            cow.setMilkProgress(0);
                            System.out.println("현재 남은 자금: " + money + "원");
                            System.out.println("=========================");
                        } else if (yesOrNo.equalsIgnoreCase("No") || yesOrNo.equalsIgnoreCase("N")) {
                            System.out.println("우유 수확을 취소합니다.");
                            return;
                        } else {
                            System.out.println("잘못 입력했습니다. 메인으로 돌아갑니다.");
                            return;
                        }
                    }
                } else if (barns[whichBarns - 1] instanceof Sheep) {    //양
                    Sheep sheep = (Sheep) barns[whichBarns - 1];
                    //생산 완료
                    if (sheep.getWoolLength() >= sheep.getProductionPeriod()) {
                        System.out.println("🧶양털을 수확합니다.");
                        money = money + (sheep.getProductPrice() * sheep.getWoolLength());
                        sheep.setWoolLength(0);
                        System.out.println("현재 남은 자금: " + money + "원");
                        System.out.println("=========================");

                    } else {    //생산물 없음
                        System.out.println("⚠️양털이 다 자라지 않았습니다. 진짜 수확하시겠습니까?");
                        System.out.print("Yes/NO?: ");
                        String yesOrNo = sc.nextLine();

                        if (yesOrNo.equalsIgnoreCase("Yes") || yesOrNo.equalsIgnoreCase("Y")) {
                            System.out.println("🧶양털을 수확합니다.");
                            System.out.println("최소 길이가 부족해서 돈을 못 받았습니다.");
                            sheep.setWoolLength(0);
                            System.out.println("현재 남은 자금: " + money + "원");
                            System.out.println("=========================");
                        } else if (yesOrNo.equalsIgnoreCase("No") || yesOrNo.equalsIgnoreCase("N")) {
                            System.out.println("양털 수확을 취소합니다.");
                            return;
                        } else {
                            System.out.println("잘못 입력했습니다. 메인으로 돌아갑니다.");
                            return;
                        }
                    }
                }
            }
        }
    }

    //5. 가축 판매
    public void sellAnimal() {
        System.out.println("=========================");
        System.out.println("[🧮가축 판매]");
        //축사 번호 선택
        System.out.println("가축을 판매할 축사를 골라주세요.");
        showBarns();
        showAnimalPrice();
        System.out.println("=========================");

        System.out.print("축사 번호 선택: ");

        // 입력받은 값이 정수인지 확인하기 > 입력값을 소비하지 않음
        if (!sc.hasNextInt()) {     // 정수가 아니면 true
            System.out.println("숫자를 입력해주세요."); // 경고문
            sc.nextLine();          // 입력된 값을 소비함
            return;                 //메인으로 돌아감
        }

        int whichBarns = sc.nextInt();
        sc.nextLine();

        if (whichBarns > 3 || whichBarns < 1) {       //잘못된 번호
            System.out.println("잘못된 번호를 골랐습니다. 메인으로 돌아갑니다.");
            return;
        } else if (whichBarns == 0) {
            System.out.println("취소를 눌렀습니다. 메인으로 돌아갑니다.");
            return;
        } else {
            if (barns[whichBarns - 1] == null) {      //비어있는 축사
                System.out.println("빈 축사입니다. 메인으로 돌아갑니다.");
                return;
            } else {                                    //안 비어있는 축사 >> 가축 판매
                System.out.println("⚠️정말 " + barns[whichBarns - 1].getName() + "을/를 판매하시겠습니까?");
                System.out.print("Yes/NO?: ");
                String yesOrNo = sc.nextLine();

                if (yesOrNo.equalsIgnoreCase("Yes") || yesOrNo.equalsIgnoreCase("Y")) {
                    System.out.println("💸"+ barns[whichBarns - 1].getName() + "을/를 판매합니다.");
                    money = money + barns[whichBarns - 1].getAnimalPrice();
                    barns[whichBarns - 1] = null;
                    System.out.println("현재 남은 자금: " + money + "원");
                    System.out.println("=========================");
                } else if (yesOrNo.equalsIgnoreCase("No") || yesOrNo.equalsIgnoreCase("N")) {
                    System.out.println("가축 판매를 취소합니다.");
                    return;
                } else {
                    System.out.println("잘못 입력했습니다. 메인으로 돌아갑니다.");
                    return;
                }
            }
        }
    }

}

