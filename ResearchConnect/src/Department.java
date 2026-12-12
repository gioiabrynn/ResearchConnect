import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Enum that holds all department names
 */
public enum Department {
	ACCOUNTING("Accounting"),
	AFRICANA_STUDIES("Africana Studies"),
	AMERICAN_STUDIES("American Studies"),
	BEHAVIORAL_NEUROSCIENCE("Behavioral Neuroscience"),
	BIOCHEMISTRY_MOLECULAR_BIOLOGY("Biochemistry/Molecular Biology"),
	BIOLOGY("Biology"),
	BUSINESS_ADMINISTRATION("Business Administration"),
	BUSINESS_ANALYTICS("Business Analytics"),
	CHEMISTRY("Chemistry"),
	CHILDHOOD_STUDIES("Childhood Studies"),
	COASTAL_ZONE_MANAGEMENT("Coastal Zone Management"),
	COMMUNITY_LEADERSHIP_AND_SOCIAL_CHANGE("Commnty Leadrsip & Social Chan"),
	COMMUNICATION_SCIENCES_AND_DISORDERS("Communication Sciences & Disorders"),
	COMMUNICATION_STUDIES("Communication Studies"),
	COMPUTER_INFORMATION_SYSTEMS("Computer Information Systems"),
	COMPUTER_SCIENCE("Computer Science"),
	COUNSELING("Counseling"),
	CRIMINAL_JUSTICE("Criminal Justice"),
	DATA_SCIENCE_AND_STRATEGIC_ANALYTICS("Data Science & Strategic Analytics"),
	DIGITAL_STUDIES("Digital Studies"),
	ECONOMICS("Economics"),
	EDUCATION("Education"),
	EDUCATION_AND_HUMAN_DEVELOPMENT("Education and Human Developmnt"),
	ENTREPRENEURSHIP("Entrepreneurship"),
	ENVIRONMENTAL("Environmental"),
	ESPORTS_MANAGEMENT("Esports Management"),
	EXERCISE_SCIENCE("Exercise Science"),
	FINANCE("Finance"),
	FIRST_YEAR_STUDIES("First Year Studies"),
	GENERAL_ARTS_AND_HUMANITIES_GAH("General Arts & Humanities-GAH"),
	GENERAL_INTEGR_AND_SYNTH_GIS("General Integr & Synth-GIS"),
	GENERAL_INTERDISCIP_SKILLS_GEN("General Interdiscip Skills-GEN"),
	GENERAL_NAT_SCI_AND_MATH_GNM("General Nat Sci & Math -GNM"),
	GENERAL_SOCIAL_AND_BEHAV_SCI_GSS("General Social & Behav Sci-GSS"),
	GEOLOGY("Geology"),
	GERONTOLOGY("Gerontology"),
	GLOBAL_STUDIES("Global Studies"),
	HEALTH_SCIENCE("Health Science"),
	HEALTHCARE_ADMIN_AND_LEADERSHIP("Healthcare Admin & Leadership"),
	HEMP_AND_CANNABIS_BUSINESS_MGMT("Hemp & Cannabis Business Mgmt"),
	HISTORICAL_STUDIES("Historical Studies"),
	HOLOCAUST_AND_GENOCIDE_STUDIES("Holocaust & Genocide Studies"),
	HOSP_TOURISM_AND_EVENT_MGMT("Hosp., Tourism & Event Mgmt."),
	INSTRUCTIONAL_TECHNOLOGY("Instructional Technology"),
	INTEGRATIVE_HEALTH("Integrative Health"),
	JEWISH_STUDIES("Jewish Studies"),
	LANGUAGES_AND_CULTURAL_STUDIES("Languages and Cultural Studies"),
	LATIN_AND_CARIBBEAN_STUDIES("Latin & Caribbean Studies"),
	LITERATURE("Literature"),
	MARINE_SCIENCE("Marine Science"),
	MATHEMATICS("Mathematics"),
	NURSING("Nursing"),
	OCCUPATIONAL_THERAPY("Occupational Therapy"),
	ORGANIZATIONAL_LEADERSHIP("Organizational Leadership"),
	PERFORMING_ARTS("Performing Arts"),
	PHILOSOPHY_AND_RELIGION("Philosophy and Religion"),
	PHYSICAL_THERAPY("Physical Therapy"),
	PHYSICS("Physics"),
	POLITICAL_SCIENCE("Political Science"),
	PSYCHOLOGY("Psychology"),
	PUBLIC_HEALTH("Public Health"),
	SOCIAL_WORK("Social Work"),
	SOCIOLOGY_AND_ANTHROPOLOGY("Sociology and Anthropology"),
	STUDIES_IN_THE_ARTS_PERFORMING("Studies in the Arts - Performing"),
	SUSTAINABILITY("Sustainability"),
	VICTIMOLOGY_AND_VICT_SERVICES("Victimology & Vict Services"),
	VISUAL_ARTS("Visual Arts"),
	WOMEN_GENDER_AND_SEXUALITY("Women, Gender, & Sexuality"),
	WRITING("Writing");
	
	private final String displayName;
	
	// Links a department to a list of its majors
	private static final Map<Department, List<Major>> MAJORS_BY_DEPT = new EnumMap<>(Department.class);
	
	// Links a department string back to its enum
	private static final Map<String, Department> DEPT_BY_NAME = new HashMap<>();
	
	private static boolean majorsLoaded = false;

	static {
	    for (Department dept : values()) {
	    	// Populates the maps
	        MAJORS_BY_DEPT.put(dept, new ArrayList<>());
	        DEPT_BY_NAME.put(dept.displayName, dept);
	    }
	}
	
	//Loads the Major enum only when getMajors is first called.
	private static void loadMajors() {
	    if (!majorsLoaded) {
	        for (Major major : Major.values()) {
	            MAJORS_BY_DEPT.get(major.getDepartment()).add(major);
	        }

	        majorsLoaded = true;
	    }
	}
	
	// Constructor
	Department(String displayName) {
		this.displayName = displayName;
	}
	
	// Returns the original string for a department
	public String getDisplayName() {
		return displayName;
	}
	
	// Returns a list of majors in a department
	public List<Major> getMajors() {
	    loadMajors();
	    return MAJORS_BY_DEPT.get(this);
	}
	
	// Gets the enum name from a string
	public static Department fromDisplayName(String name) {
		return DEPT_BY_NAME.get(name);
	}
}