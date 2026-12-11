package champollion;

public class ServicePrevu {
	// TODO : implémenter cette classe

	private UE ue;
	private int volumeCM;
	private int volumeTD;
	private int volumeTP;

	public ServicePrevu(UE ue, int volCm, int volTd, int volTP){
		this.ue = ue;
		this.volumeCM = volCm;
		this.volumeTD = volTd;
		this.volumeTP = volTP;
	}

	public UE getUe(){
		return ue;
	}

	public int getVolumeCM(){
		return volumeCM;
	}

	public int getVolumeTD(){
		return volumeTD;
	}

	public int getVolumeTP(){
		return volumeTP;
	}

}
