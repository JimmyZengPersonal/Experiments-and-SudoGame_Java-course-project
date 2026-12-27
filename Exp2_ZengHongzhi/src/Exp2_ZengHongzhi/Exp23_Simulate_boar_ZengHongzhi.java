package Exp2_ZengHongzhi;

//定义一个PCI接口，包含启动、运行和关闭的方法
interface PCI {
	void start();
	void run();
	void stop();
}

//显卡类实现PCI接口
class GraphicsCard implements PCI {
	public void start() {
		System.out.println("显卡启动");
	}
	public void run() {
		System.out.println("显卡运行");
	}
	public void stop() {
		System.out.println("显卡停止");
	}
}

//声卡类实现PCI接口
class SoundCard implements PCI {
	public void start() {
		System.out.println("声卡启动");
	}
	public void run() {
		System.out.println("声卡运行");
	}
	public void stop() {
		System.out.println("声卡停止");
	}
}

//网卡类实现PCI接口
class NetworkCard implements PCI {
	public void start() {
		System.out.println("网卡启动");
	}
	public void run() {
		System.out.println("网卡运行");
	}
	public void stop() {
		System.out.println("网卡停止");
	}
}

//主板类，包含PCI数组
class Motherboard {
	private PCI[] pciSlots = new PCI[5];

	public void addPCIDevice(PCI device, int slotNumber) {
		if (slotNumber >= 0 && slotNumber < pciSlots.length) {
			pciSlots[slotNumber] = device;
		} else {
			System.out.println("插槽编号无效");
		}
	}

	public void startDevices() {
		System.out.println("[开机]");
		for (PCI device : pciSlots) {
			if (device != null) {
				device.start();
				device.run();
			}
		}
	}

	public void stopDevices() {
		System.out.println("[关机]");
		for (int i = pciSlots.length - 1; i >= 0; i--) {
			if (pciSlots[i] != null) {
				pciSlots[i].stop();
			}
		}
	}
}

//计算机类，包含主板
class Computer {
	private Motherboard motherboard;

	public Computer() {
		motherboard = new Motherboard();
	}

	public void addPCICard(PCI card, int slotNumber) {
		motherboard.addPCIDevice(card, slotNumber);
	}
	
	public void powerOn() {
		motherboard.startDevices();
	}

	public void powerOff() {
		motherboard.stopDevices();
	}
}

public class Exp23_Simulate_boar_ZengHongzhi {
	public static void main(String[] args) {
        Computer computer = new Computer();

        // 添加设备到主板的PCI插槽
        computer.addPCICard(new GraphicsCard(), 0);
        computer.addPCICard(new SoundCard(), 1);
        computer.addPCICard(new NetworkCard(), 2);

        // 开机
        computer.powerOn();

        // 关机
        computer.powerOff();
    }
}
