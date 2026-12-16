package online.hegner.mwapigen.wikipedia.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.RequiredArgsConstructor;
import lombok.Getter;
import online.hegner.mwapigen.wikipedia.Site;

@Getter
@RequiredArgsConstructor
public enum UserGroup {
	STAR("*"),
	ABUSEFILTER("abusefilter"),
	ABUSEFILTER_HELPER("abusefilter-helper"),
	ACCOUNTCREATOR("accountcreator"),
	AUTOCONFIRMED("autoconfirmed"),
	AUTOPATROLLED("autopatrolled"),
	AUTOREVIEW("autoreview"),
	AUTOREVIEWER("autoreviewer"),
	BOT("bot"),
	BUREAUCRAT("bureaucrat"),
	CENTRALNOTICEADMIN("centralnoticeadmin"),
	CHECKUSER("checkuser"),
	COMMUNITY_WISHLIST_MANAGER("community-wishlist-manager"),
	CONFIRMED("confirmed"),
	COPYVIOBOT("copyviobot"),
	EDITOR("editor"),
	ELECTIONCLERK("electionclerk"),
	EVENT_ORGANIZER("event-organizer"),
	EVENTCOORDINATOR("eventcoordinator"),
	EXTENDEDCONFIRMED("extendedconfirmed"),
	EXTENDEDMOVER("extendedmover"),
	FILEMOVER("filemover"),
	FLOOD("flood"),
	FLOW_BOT("flow-bot"),
	FOUNDER("founder"),
	GLOBAL_RENAMER("global-renamer"),
	IMAGE_REVIEWER("image-reviewer"),
	IMPORT("import"),
	INTERFACE_ADMIN("interface-admin"),
	IPBLOCK_EXEMPT("ipblock-exempt"),
	MASSMESSAGE_SENDER("massmessage-sender"),
	NO_IPINFO("no-ipinfo"),
	NORATELIMIT("noratelimit"),
	OAUTHADMIN("oauthadmin"),
	PATROLLER("patroller"),
	PROPERTYCREATOR("propertycreator"),
	PUSH_SUBSCRIPTION_MANAGER("push-subscription-manager"),
	RESEARCHER("researcher"),
	REVIEWER("reviewer"),
	ROLLBACKER("rollbacker"),
	STEWARD("steward"),
	SUPPRESS("suppress"),
	SYSOP("sysop"),
	TEMP("temp"),
	TEMPLATEEDITOR("templateeditor"),
	TEMPORARY_ACCOUNT_VIEWER("temporary-account-viewer"),
	TRANSLATIONADMIN("translationadmin"),
	TRANSWIKI("transwiki"),
	UPLOADER("uploader"),
	UPWIZCAMPEDITORS("upwizcampeditors"),
	USER("user"),
	WIKIDATA_STAFF("wikidata-staff"),
	WMF_OFFICEIT("wmf-officeit"),
	WMF_SUPPORTSAFETY("wmf-supportsafety"),
	;
	private final String name;

	@JsonValue
	public String getJsonValue() {
		return name;
	}

	@JsonCreator
	public static UserGroup fromJson(String name) {
		for (var value : values()) {
			if (value.getName().equals(name)) return value;
		}
		throw new IllegalArgumentException("Unknown user group " + name);
	}
}
