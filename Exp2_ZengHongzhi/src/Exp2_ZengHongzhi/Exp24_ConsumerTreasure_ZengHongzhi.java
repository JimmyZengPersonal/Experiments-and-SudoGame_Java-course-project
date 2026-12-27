package Exp2_ZengHongzhi;

import java.util.Scanner;
import java.util.ArrayList;

// 银行卡类
class BankCard {
    private String id;
    private String name;
    private String password;
    private double balance;

    public BankCard(String id, String name, String password, double balance) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // 检查密码是否正确
    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    // 扣款
    public boolean deduct(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

// 消费宝类
class ConsumptionTreasure {
    private String password;
    private ArrayList
    <BankCard> linkedCards;

    public ConsumptionTreasure(String password) {
        this.password = password;
        this.linkedCards = new ArrayList<>();
    }
    
    public String getPassword() {
        return password;
    }

    // 关联银行卡
    public void linkCard(BankCard card, String password) {
        if (password.equals(this.password)) {
            linkedCards.add(card);
            System.out.println("银行卡 " + card.getName() + " 关联成功！");
        } else {
            System.out.println("密码错误，无法关联银行卡！");
        }
    }

    // 取消关联银行卡
    public void unlinkCard(BankCard card, String password) {
        if (password.equals(this.password)) {
            linkedCards.remove(card);
            System.out.println("银行卡 " + card.getName() + " 取消关联成功！");
        } else {
            System.out.println("密码错误，无法取消关联银行卡！");
        }
    }
    
    // 支付
    public void pay(double amount) {
        double totalBalance = 0;
        for (BankCard card : linkedCards) {
            totalBalance += card.getBalance();
        }

        if (totalBalance < amount) {
            System.out.println("支付失败，所有银行卡余额不足！");
            return;
        }

        System.out.println("向商家支付 " + amount + " 元，支付情况如下：");
        for (BankCard card : linkedCards) {
            double paidAmount = 0;
            if (amount > 0) {
                if (card.deduct(amount)) {
                    paidAmount = amount;
                } else {
                    paidAmount = card.getBalance();
                    card.deduct(paidAmount);
                }
                amount -= paidAmount;
                System.out.println(card.getName() + " 支付 " + paidAmount + " 元，余额 " + card.getBalance() + " 元。");
            }
        }
    }
}

public class Exp24_ConsumerTreasure_ZengHongzhi {
	public static void main(String[] args) {
        BankCard icbcCard = new BankCard("ICBC123", "工商银行卡", "icbc123pwd", 1000);
        BankCard ccbCard = new BankCard("CCB456", "建设银行卡", "ccb456pwd", 2000);

        ConsumptionTreasure treasure = new ConsumptionTreasure("123456");
        treasure.linkCard(icbcCard, "123456");
        treasure.linkCard(ccbCard, "123456");
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入消费宝密码：");
        String password = scanner.nextLine();

        if (password.equals(treasure.getPassword())) {
            System.out.print("请输入支付金额：");
            double amount = scanner.nextDouble();
            treasure.pay(amount);
        } else {
            System.out.println("密码错误，支付失败！");
        }

        scanner.close();
    }
}
