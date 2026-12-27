package Exp2_ZengHongzhi;

import java.util.Calendar;

//员工类
abstract class Employee {
	private String empId;
	private String name;
	private String birthDate;

	public Employee(String empId, String name, String birthDate) {
		this.empId = empId;
   	this.name = name;
   	this.birthDate = birthDate;
	}

	public String getEmpId() {
		return empId;
	}

	public String getName() {
		return name;
	}

	public String getBirthDate() {
		return birthDate;
	}

	// 抽象方法，计算员工月薪
	public abstract double calculateMonthlySalary();

	// 检查是否是生日月份
	public boolean isBirthdayMonth() {
		Calendar today = Calendar.getInstance();
		int currentMonth = today.get(Calendar.MONTH) + 1; // 月份从0开始计数，所以要加1
		int birthMonth = Integer.parseInt(birthDate.split("-")[1]);
		return currentMonth == birthMonth;
	}
}

//领固定月薪的员工类
class SalariedEmployee extends Employee {
	private double monthlySalary;

	public SalariedEmployee(String empId, String name, String birthDate, double monthlySalary) {
   	super(empId, name, birthDate);
   	this.monthlySalary = monthlySalary;
	}

	@Override
	public double calculateMonthlySalary() {
		if (isBirthdayMonth()) {
			return monthlySalary + 100; // 生日月份额外发放100元红包
		} else {
			return monthlySalary;
		}
	}
}

//计时取酬的员工类
class HourlyEmployee extends Employee {
	private int hoursWorked;
	private double hourlyRate;

	public HourlyEmployee(String empId, String name, String birthDate, int hoursWorked, double hourlyRate) {
		super(empId, name, birthDate);
		this.hoursWorked = hoursWorked;
		this.hourlyRate = hourlyRate;
	}

	@Override
	public double calculateMonthlySalary() {
		double monthlySalary;
		if (hoursWorked > 160) {
			monthlySalary = 160 * hourlyRate + (hoursWorked - 160) * hourlyRate * 1.5;
		} else {
			monthlySalary = hoursWorked * hourlyRate;
		}
		if (isBirthdayMonth()) {
			monthlySalary += 100; // 生日月份额外发放100元红包
		}
		return monthlySalary;
	}
}

//按销售额提成的员工类
class CommissionEmployee extends Employee {
	private double grossSales;
	private double commissionRate;

	public CommissionEmployee(String empId, String name, String birthDate, double grossSales, double commissionRate) {
		super(empId, name, birthDate);
		this.grossSales = grossSales;
		this.commissionRate = commissionRate;
	}

	@Override
	public double calculateMonthlySalary() {
		double monthlySalary = grossSales * commissionRate;
		if (isBirthdayMonth()) {
			monthlySalary += 100; // 生日月份额外发放100元红包
		}
		return monthlySalary;
	}
}

//带底薪并按销售额提成的员工类
class BasePlusCommissionEmployee extends CommissionEmployee {
	private double baseSalary;

	public BasePlusCommissionEmployee(String empId, String name, String birthDate, double grossSales, double commissionRate, 
			double baseSalary) {
		super(empId, name, birthDate, grossSales, commissionRate);
		this.baseSalary = baseSalary;
	}

	@Override
	public double calculateMonthlySalary() {
		double commissionSalary = super.calculateMonthlySalary();
		double totalSalary = commissionSalary + baseSalary;
		if (isBirthdayMonth()) {
			totalSalary += 100; // 生日月份额外发放100元红包
		}
		return totalSalary;
	}
}

public class Exp21_Payrollsystem_ZengHongzhi {
	public static void main(String[] args) {
        // 创建员工数组，包含各种类型的员工
        Employee[] employees = {
            new SalariedEmployee("1001", "张三", "2000-05-16", 5000),
            new HourlyEmployee("1002", "李四", "2001-11-10", 176, 30),
            new CommissionEmployee("1003", "王五", "2000-03-18", 100000, 0.06),
            new BasePlusCommissionEmployee("1004", "赵六", "2002-08-22", 80000, 0.04, 2000)
        };

        // 输出每个员工的工号、姓名、出生年月和月收入
        for (Employee employee : employees) {
            System.out.println("工号：" + employee.getEmpId());
            System.out.println("姓名：" + employee.getName());
            System.out.println("出生年月：" + employee.getBirthDate());
            System.out.println("月收入：" + employee.calculateMonthlySalary());
            System.out.println();
        }
    }
}
