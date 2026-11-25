import java.util.HashMap;
import java.util.Map;

public enum Major {
	ACCOUNTING_BS("Accounting, BS", Department.ACCOUNTING),
	ACCOUNTING_MS("Accounting, MS", Department.ACCOUNTING),
	AFRICANA_STUDIES_BA("Africana Studies, BA", Department.AFRICANA_STUDIES),
	AMERICAN_STUDIES_MA("American Studies, MA", Department.AMERICAN_STUDIES),
	BIOCHEMISTRY_MOLECULAR_BIOLOGY_BS("Biochemistry / Molecular Biology, BS", Department.BIOCHEMISTRY_MOLECULAR_BIOLOGY),
	BIOLOGY_BA("Biology, BA", Department.BIOLOGY),
	BIOLOGY_BS("Biology, BS", Department.BIOLOGY),
	BUSINESS_ADMINISTRATION_BA("Business Administration, BA", Department.BUSINESS_ADMINISTRATION),
	BUSINESS_ADMINISTRATION_BS("Business Administration, BS", Department.BUSINESS_ADMINISTRATION),
	BUSINESS_ADMINISTRATION_MSA("Business Administration, MSA", Department.BUSINESS_ADMINISTRATION),
	BUSINESS_ANALYTICS_BS("Business Analytics, BS", Department.BUSINESS_ANALYTICS),
	CHEMISTRY_BA("Chemistry, BA", Department.CHEMISTRY),
	CHEMISTRY_BS("Chemistry, BS", Department.CHEMISTRY),
	COASTAL_ZONE_MANAGEMENT_MS("Coastal Zone Management, MS", Department.COASTAL_ZONE_MANAGEMENT),
	COASTAL_ZONE_MANAGEMENT_PSM("Coastal Zone Management, PSM", Department.COASTAL_ZONE_MANAGEMENT),
	SPEECH_LANGUAGE_PATHOLOGY_MS("Speech Language Pathology, MS", Department.COMMUNICATION_SCIENCES_AND_DISORDERS),
	COMMUNICATION_STUDIES_BA("Communication Studies, BA", Department.COMMUNICATION_STUDIES),
	COMPUTER_INFORMATION_SYSTEMS_BS("Computer Information Systems, BS", Department.COMPUTER_INFORMATION_SYSTEMS),
	COMPUTER_SCIENCE_BS("Computer Science, BS", Department.COMPUTER_SCIENCE),
	COMPUTING_BA("Computing, BA", Department.COMPUTER_SCIENCE),
	COUNSELING_MA("Counseling, MA", Department.COUNSELING),
	CRIMINAL_JUSTICE_BS("Criminal Justice, BS", Department.CRIMINAL_JUSTICE),
	CRIMINAL_JUSTICE_MA("Criminal Justice, MA", Department.CRIMINAL_JUSTICE),
	DATA_SCIENCE_AND_STRATEGIC_ANALYSIS_MS("Data Science and Strategic Analysis, MS", Department.DATA_SCIENCE_AND_STRATEGIC_ANALYTICS),
	DIGITAL_STUDIES_BA("Digital Studies, BA", Department.DIGITAL_STUDIES),
	ECONOMICS_BA("Economics, BA", Department.ECONOMICS),
	EDUCATION_MA("Education, MA", Department.EDUCATION),
	EDUCATION_AND_HUMAN_DEVELOPMENT_BA("Education and Human Development, BA", Department.EDUCATION_AND_HUMAN_DEVELOPMENT),
	TEACHER_EDUCATION_BA("Teacher Education, BA", Department.EDUCATION_AND_HUMAN_DEVELOPMENT),
	ENTREPRENEURSHIP_BS("Entrepeneurship, BS", Department.ENTREPRENEURSHIP),
	ENVIRONMENTAL_SCIENCE_BS("Environmental Science, BS", Department.ENVIRONMENTAL),
	ENVIRONMENTAL_SCIENCE_PSM("Environmental Science, PSM", Department.ENVIRONMENTAL),
	ENVIRONMENTAL_STUDIES_BA("Environmental Studies, BA", Department.ENVIRONMENTAL),
	ESPORTS_MANAGEMENT_BS("Esports Management, BS", Department.ESPORTS_MANAGEMENT),
	EXERCISE_SCIENCE_BS("Exercise Science, BS", Department.EXERCISE_SCIENCE),
	FINANCE_BS("Finance, BS", Department.FINANCE),
	LIBERAL_STUDIES_BA("Liberal Studies, BA", Department.GENERAL_ARTS_AND_HUMANITIES_GAH),
	GEOLOGY_BA("Geology, BA", Department.GEOLOGY),
	GEOLOGY_BS("Geology, BS", Department.GEOLOGY),
	HEALTH_SCIENCE_BS("Health Science, BS", Department.HEALTH_SCIENCE),
	HEALTHCARE_ADMINISTRATION_AND_LEADERSHIP_MBA("Healthcare Administration and Leadership, MBA", Department.HEALTHCARE_ADMIN_AND_LEADERSHIP),
	HEMP_AND_CANNABIS_BUSINESS_MANAGEMENT_BS("Hemp and Cannabis Business Management, BS", Department.HEMP_AND_CANNABIS_BUSINESS_MGMT),
	HISTORICAL_STUDIES_BA("Historical Studies, BA", Department.HISTORICAL_STUDIES),
	HOLOCAUST_AND_GENOCIDE_STUDIES_MA("Holocaust and Genocide Studies, MA", Department.HOLOCAUST_AND_GENOCIDE_STUDIES),
	HOSPITALITY_TOURISM_AND_EVENT_MANAGEMENT_BS("Hospitality, Tourism and Event Management, BS", Department.HOSP_TOURISM_AND_EVENT_MGMT),
	INSTRUCTIONAL_TECHNOLOGIES_MA("Instructional Technologies, MA", Department.INSTRUCTIONAL_TECHNOLOGY),
	LANGUAGES_AND_CULTURE_STUDIES_BA("Languages and Culture Studies, BA", Department.LANGUAGES_AND_CULTURAL_STUDIES),
	LITERATURE_BA("Literature, BA", Department.LITERATURE),
	MARINE_SCIENCE_BA("Marine Science, BA", Department.MARINE_SCIENCE),
	MARINE_SCIENCE_BS("Marine Science, BS", Department.MARINE_SCIENCE),
	MATHEMATICS_BA("Mathematics, BA", Department.MATHEMATICS),
	MATHEMATICS_BS("Mathematics, BS", Department.MATHEMATICS),
	NURSING_BSN("Nursing, BSN", Department.NURSING),
	NURSING_DNP("Nursing, DNP", Department.NURSING),
	NURSING_MSN("Nursing, MSN", Department.NURSING),
	OCCUPATIONAL_THERAPY_MS("Occupational Therapy, MS", Department.OCCUPATIONAL_THERAPY),
	ORGANIZATIONAL_LEADERSHIP_EDD("Organizational Leadership, EdD", Department.ORGANIZATIONAL_LEADERSHIP),
	PERFORMING_ARTS_BA("Performing Arts, BA", Department.PERFORMING_ARTS),
	PHILOSOPHY_AND_RELIGION_BA("Philosophy and Religion, BA", Department.PHILOSOPHY_AND_RELIGION),
	PHYSICAL_THERAPY_DPT("Physical Therapy, DPT", Department.PHYSICAL_THERAPY),
	APPLIED_PHYSICS_BA("Applied Physics, BA", Department.PHYSICS),
	APPLIED_PHYSICS_BS("Applied Physics, BS", Department.PHYSICS),
	POLITICAL_SCIENCE_BA("Political Science, BA", Department.POLITICAL_SCIENCE),
	PSYCHOLOGY_BA("Psychology, BA", Department.PSYCHOLOGY),
	PSYCHOLOGY_BS("Psychology, BS", Department.PSYCHOLOGY),
	PUBLIC_HEALTH_BS("Public Health, BS", Department.PUBLIC_HEALTH),
	PUBLIC_HEALTH_MPH("Public Health, MPH", Department.PUBLIC_HEALTH),
	SOCIAL_WORK_BS("Social Work, BS", Department.SOCIAL_WORK),
	SOCIAL_WORK_MSW("Social Work, MSW", Department.SOCIAL_WORK),
	SOCIOLOGY_AND_ANTHROPOLOGY_BA("Sociology and Anthropology, BA", Department.SOCIOLOGY_AND_ANTHROPOLOGY),
	SUSTAINABILITY_BA("Sustainability, BA", Department.SUSTAINABILITY),
	SUSTAINABILITY_BS("Sustainability, BS", Department.SUSTAINABILITY),
	VISUAL_ARTS_BA("Visual Arts, BA", Department.VISUAL_ARTS),
	VISUAL_ARTS_BFA("Visual Arts, BFA", Department.VISUAL_ARTS);

	private final String displayName;
	private final Department department;
	
	// Links a major string back to its enum
	private static final Map<String, Major> MAJOR_BY_NAME = new HashMap<>();
	
	static { // Runs once to set up the class
		for (Major major : values()) {
			MAJOR_BY_NAME.put(major.displayName, major);
		}
	}
	
	// Constructor
	Major(String displayName, Department department) {
		this.displayName = displayName;
		this.department = department;
	}
	
	// Gets the original string for a major
	public String getDisplayName() {
		return displayName;
	}
	
	// Gets the department a major is in
	public Department getDepartment() {
		return department;
	}
	
	// Gets the enum name from a string
	public static Major fromDisplayName(String name) {
		return MAJOR_BY_NAME.get(name);
	}
}
