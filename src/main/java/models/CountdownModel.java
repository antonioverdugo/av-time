package models;

public class CountdownModel {
	// Atributos
	private int id;
	private String speaker;
	private int minutes;
	private int seconds;

	// Constructor
	public CountdownModel() {
	}

	public CountdownModel(String speaker, int minutes, int seconds) {
		this.speaker = speaker;
		this.minutes = minutes;
		this.seconds = seconds;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSpeaker() {
		return speaker;
	}

	public void setSpeaker(String speaker) {
		this.speaker = speaker;
	}

	public int getMinutes() {
		return minutes;
	}

	public void setMinutes(int minutes) {
		this.minutes = minutes;
	}

	public int getSeconds() {
		return seconds;
	}

	public void setSeconds(int seconds) {
		this.seconds = seconds;
	}

}
