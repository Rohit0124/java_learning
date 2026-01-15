package JavaPackage;

class SaleDepart extends Thread {
	AutoMobile autoMobile;

	SaleDepart(AutoMobile autoMobile) {
		this.autoMobile = autoMobile;
	}

	public void run() {
		while (true) {
			try {
				this.autoMobile.sale();
				Thread.sleep(2000);
			} catch (Exception e) {
			}
		}
	}
}