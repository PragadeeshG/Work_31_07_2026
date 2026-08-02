package com.test1;

public class ScopedMetadataIdRetrieverResult {
	private Integer recordKey;
	private Integer retrievingMetadataConCode;
	private String retrievingMetadataConCodePosition;
	private String retrievingMetadataConCodeLength;
	private String conditionResultDigitsPosition;
	private String conditionResultDigitsLength;
	private String requiredTaxPosition;
	private String requiredTaxLength;
	private String fundraisingIdLength;
	private String fundraisingSpace;
	private String pulseSpaceName;
	private String futureMarket;

	public ScopedMetadataIdRetrieverResult() {

	}

	public ScopedMetadataIdRetrieverResult(Integer recordKey, Integer retrievingMetadataConCode,
			String retrievingMetadataConCodePosition, String retrievingMetadataConCodeLength,
			String conditionResultDigitsPosition, String conditionResultDigitsLength, String requiredTaxPosition,
			String requiredTaxLength, String fundraisingIdLength, String fundraisingSpace, String pulseSpaceName,
			String futureMarket) {
		super();
		this.recordKey = recordKey;
		this.retrievingMetadataConCode = retrievingMetadataConCode;
		this.retrievingMetadataConCodePosition = retrievingMetadataConCodePosition;
		this.retrievingMetadataConCodeLength = retrievingMetadataConCodeLength;
		this.conditionResultDigitsPosition = conditionResultDigitsPosition;
		this.conditionResultDigitsLength = conditionResultDigitsLength;
		this.requiredTaxPosition = requiredTaxPosition;
		this.requiredTaxLength = requiredTaxLength;
		this.fundraisingIdLength = fundraisingIdLength;
		this.fundraisingSpace = fundraisingSpace;
		this.pulseSpaceName = pulseSpaceName;
		this.futureMarket = futureMarket;
	}

	public Integer getRecordKey() {
		return recordKey;
	}

	public void setRecordKey(Integer recordKey) {
		this.recordKey = recordKey;
	}

	public Integer getRetrievingMetadataConCode() {
		return retrievingMetadataConCode;
	}

	public void setRetrievingMetadataConCode(Integer retrievingMetadataConCode) {
		this.retrievingMetadataConCode = retrievingMetadataConCode;
	}

	public String getRetrievingMetadataConCodePosition() {
		return retrievingMetadataConCodePosition;
	}

	public void setRetrievingMetadataConCodePosition(String retrievingMetadataConCodePosition) {
		this.retrievingMetadataConCodePosition = retrievingMetadataConCodePosition;
	}

	public String getRetrievingMetadataConCodeLength() {
		return retrievingMetadataConCodeLength;
	}

	public void setRetrievingMetadataConCodeLength(String retrievingMetadataConCodeLength) {
		this.retrievingMetadataConCodeLength = retrievingMetadataConCodeLength;
	}

	public String getConditionResultDigitsPosition() {
		return conditionResultDigitsPosition;
	}

	public void setConditionResultDigitsPosition(String conditionResultDigitsPosition) {
		this.conditionResultDigitsPosition = conditionResultDigitsPosition;
	}

	public String getConditionResultDigitsLength() {
		return conditionResultDigitsLength;
	}

	public void setConditionResultDigitsLength(String conditionResultDigitsLength) {
		this.conditionResultDigitsLength = conditionResultDigitsLength;
	}

	public String getRequiredTaxPosition() {
		return requiredTaxPosition;
	}

	public void setRequiredTaxPosition(String requiredTaxPosition) {
		this.requiredTaxPosition = requiredTaxPosition;
	}

	public String getRequiredTaxLength() {
		return requiredTaxLength;
	}

	public void setRequiredTaxLength(String requiredTaxLength) {
		this.requiredTaxLength = requiredTaxLength;
	}

	public String getFundraisingIdLength() {
		return fundraisingIdLength;
	}

	public void setFundraisingIdLength(String fundraisingIdLength) {
		this.fundraisingIdLength = fundraisingIdLength;
	}

	public String getFundraisingSpace() {
		return fundraisingSpace;
	}

	public void setFundraisingSpace(String fundraisingSpace) {
		this.fundraisingSpace = fundraisingSpace;
	}

	public String getPulseSpaceName() {
		return pulseSpaceName;
	}

	public void setPulseSpaceName(String pulseSpaceName) {
		this.pulseSpaceName = pulseSpaceName;
	}

	public String getFutureMarket() {
		return futureMarket;
	}

	public void setFutureMarket(String futureMarket) {
		this.futureMarket = futureMarket;
	}

}
