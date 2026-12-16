package online.hegner.mwapigen.wikipedia.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/** Change tags to apply to the revision. */
@Getter
@RequiredArgsConstructor
public enum WikiloveTags {
	/** supported by: COMMONS */
	ACDC("ACDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	AFCH("AFCH", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	AI_GENERATED_SOURCE("AI-generated source", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	AJSBULKRENAME("AJSBulkRename", java.util.EnumSet.of(Site.COMMONS)),
	AWB("AWB", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.MWORG)),
	/** supported by: EN */
	ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE(
			"Addition of protection template to non-protected page", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	ADIUTOR("Adiutor", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	ANTIVANDAL_SCRIPT("AntiVandal script", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	BLOCKED_USER_EDITING_OWN_TALK_PAGE(
			"Blocked user editing own talk page", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	BOTSDC("BotSDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	CVPI("CVPI", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	CW_ENGLISH_CONVERTER("CW-English-Converter", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	CAT_A_LOT("Cat-a-lot", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	CATEGORYBATCHMANAGER("CategoryBatchManager", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	DEPICTASSIST("DepictAssist", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	DEPUTY("Deputy", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	ENHANCEDSTASH("EnhancedStash", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	FILEIMPORTER("FileImporter", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN, COMMONS */
	HOTCAT("HotCat", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: COMMONS */
	ISA("Isa", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	JWB("JWB", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	LARGE_UPLOAD_BY_A_NEW_USER("Large upload by a new user", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	NEW_USER_ADDING_PROTECTION_TEMPLATE(
			"New user adding protection template", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	NEWCOMER_TASK("Newcomer task", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OUPLOADFORM("OUploadForm", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	ONECLICKARCHIVER("OneClickArchiver", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	PERMISSIONOTRS("PermissionOTRS", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	PROVEIT_EDIT("ProveIt edit", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	QUICKEXIF("QuickEXIF", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	REDWARN("RedWarn", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	RENAMELINK("RenameLink", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	RESCALED("Rescaled", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	RFC("RfC", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	ROTATELINK("RotateLink", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	SPELL4WIKI("Spell4Wiki", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	TOOLSDC("ToolSDC", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	ULTRAVIOLET("Ultraviolet", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	VISUALFILECHANGE("VisualFileChange", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	WPCLEANER("WPCleaner", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	WIKILOOP_BATTLEFIELD("WikiLoop Battlefield", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	WIKIPORTRAITS_WEB_UPLOADER("WikiPortraits Web Uploader", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	WIKISHIELD_SCRIPT("WikiShield script", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	XFDCLOSER("XFDcloser", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	BOT_TRIAL("bot trial", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	CHANGING_TIME_OR_DURATION("changing time or duration", java.util.EnumSet.of(Site.EN)),
	CONVENIENT_DISCUSSIONS(
			"convenient-discussions", java.util.EnumSet.of(Site.EN, Site.COMMONS, Site.MWORG)),
	/** supported by: EN */
	EDITPROTECTEDHELPER("editProtectedHelper", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	EVEN_MORE_FIRENOT("even more fire!", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	EXCESSIVE_WHITESPACE("excessive whitespace", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	EXIF_CAMERA("exif_camera", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	EXIF_LOCATION("exif_location", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	FIXED_LINT_ERRORS("fixed lint errors", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	FLICKR2COMMONS("flickr2commons", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	HUGGLE("huggle", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	INVALID_TIMEDTEXT_EDIT("invalid-timedtext-edit", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	LARGE_NON_FREE_FILE("large non-free file", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	MASSMOVE("massmove", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	MOVETODRAFT("moveToDraft", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	NEW_USER_MOVE_INTO_MAINSPACE("new user move into mainspace", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE(
			"new user moving page out of userspace", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	OOZE("ooze", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	OPENAI_CODEX("openai-codex", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OPENREFINE("openrefine", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OPENREFINE_3_6("openrefine-3.6", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OPENREFINE_3_7("openrefine-3.7", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	OPENREFINE_3_8("openrefine-3.8", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	PAGESWAP("pageswap", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE(
			"possible birth or death date change", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_FORMATTING_ISSUES("possible formatting issues", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	POSSIBLE_GEOGRAPHIC_NAME_CHANGE(
			"possible geographic name change", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	POSSIBLY_OUT_OF_SCOPE("possibly out of scope", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	POTY_SCRIPT("poty-script", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	PRONOUN_CHANGE("pronoun-change", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	RAPID_DATE_FORMAT_CHANGES("rapid date format changes", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	RILLKE_MW_JS_BOT("rillke-mw-js-bot", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	SELF_PUBLISHED_SOURCE("self-published source", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	SELF_PUBLISHED_BLOG("self-published-blog", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	SHORTDESC_HELPER("shortdesc helper", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	SUNFLOWER("sunflower", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	TALK_BANNER_SHELL_CONVERSION("talk banner shell conversion", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	TEMPLATE_REMOVED("template removed", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: EN */
	TWA_AUTO_EDIT("twa-auto-edit", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN */
	TWA_GUIDED_EDIT("twa-guided-edit", java.util.EnumSet.of(Site.EN)),
	/** supported by: EN, COMMONS */
	TWINKLE("twinkle", java.util.EnumSet.of(Site.EN, Site.COMMONS)),
	/** supported by: EN */
	WAWB("wAwB", java.util.EnumSet.of(Site.EN)),
	/** supported by: COMMONS */
	WIKIDATA_FOR_FIREFOX("wikidata-for-firefox", java.util.EnumSet.of(Site.COMMONS)),
	/** supported by: COMMONS */
	WIKIDATA_FOR_WEB("wikidata-for-web", java.util.EnumSet.of(Site.COMMONS));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<WikiloveTags> set = EnumSet.noneOf(WikiloveTags.class);

		public WikiloveTags[] build() {
			return set.toArray(WikiloveTags[]::new);
		}

		/** supported by: COMMONS */
		public Builder ACDC() {
			set.add(ACDC);
			return this;
		}

		/** supported by: EN */
		public Builder AFCH() {
			set.add(AFCH);
			return this;
		}

		/** supported by: EN */
		public Builder AI_GENERATED_SOURCE() {
			set.add(AI_GENERATED_SOURCE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder AJSBULKRENAME() {
			set.add(AJSBULKRENAME);
			return this;
		}

		public Builder AWB() {
			set.add(AWB);
			return this;
		}

		/** supported by: EN */
		public Builder ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE() {
			set.add(ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ADIUTOR() {
			set.add(ADIUTOR);
			return this;
		}

		/** supported by: EN */
		public Builder ANTIVANDAL_SCRIPT() {
			set.add(ANTIVANDAL_SCRIPT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder BLOCKED_USER_EDITING_OWN_TALK_PAGE() {
			set.add(BLOCKED_USER_EDITING_OWN_TALK_PAGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder BOTSDC() {
			set.add(BOTSDC);
			return this;
		}

		/** supported by: EN */
		public Builder CVPI() {
			set.add(CVPI);
			return this;
		}

		/** supported by: EN */
		public Builder CW_ENGLISH_CONVERTER() {
			set.add(CW_ENGLISH_CONVERTER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder CAT_A_LOT() {
			set.add(CAT_A_LOT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder CATEGORYBATCHMANAGER() {
			set.add(CATEGORYBATCHMANAGER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder DEPICTASSIST() {
			set.add(DEPICTASSIST);
			return this;
		}

		/** supported by: EN */
		public Builder DEPUTY() {
			set.add(DEPUTY);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ENHANCEDSTASH() {
			set.add(ENHANCEDSTASH);
			return this;
		}

		/** supported by: COMMONS */
		public Builder FILEIMPORTER() {
			set.add(FILEIMPORTER);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder HOTCAT() {
			set.add(HOTCAT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ISA() {
			set.add(ISA);
			return this;
		}

		/** supported by: EN */
		public Builder JWB() {
			set.add(JWB);
			return this;
		}

		/** supported by: COMMONS */
		public Builder LARGE_UPLOAD_BY_A_NEW_USER() {
			set.add(LARGE_UPLOAD_BY_A_NEW_USER);
			return this;
		}

		/** supported by: EN */
		public Builder NEW_USER_ADDING_PROTECTION_TEMPLATE() {
			set.add(NEW_USER_ADDING_PROTECTION_TEMPLATE);
			return this;
		}

		/** supported by: EN */
		public Builder NEWCOMER_TASK() {
			set.add(NEWCOMER_TASK);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OUPLOADFORM() {
			set.add(OUPLOADFORM);
			return this;
		}

		/** supported by: EN */
		public Builder ONECLICKARCHIVER() {
			set.add(ONECLICKARCHIVER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder PERMISSIONOTRS() {
			set.add(PERMISSIONOTRS);
			return this;
		}

		/** supported by: EN */
		public Builder PROVEIT_EDIT() {
			set.add(PROVEIT_EDIT);
			return this;
		}

		/** supported by: COMMONS */
		public Builder QUICKEXIF() {
			set.add(QUICKEXIF);
			return this;
		}

		/** supported by: EN */
		public Builder REDWARN() {
			set.add(REDWARN);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RENAMELINK() {
			set.add(RENAMELINK);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RESCALED() {
			set.add(RESCALED);
			return this;
		}

		/** supported by: EN */
		public Builder RFC() {
			set.add(RFC);
			return this;
		}

		/** supported by: COMMONS */
		public Builder ROTATELINK() {
			set.add(ROTATELINK);
			return this;
		}

		/** supported by: COMMONS */
		public Builder SPELL4WIKI() {
			set.add(SPELL4WIKI);
			return this;
		}

		/** supported by: COMMONS */
		public Builder TOOLSDC() {
			set.add(TOOLSDC);
			return this;
		}

		/** supported by: EN */
		public Builder ULTRAVIOLET() {
			set.add(ULTRAVIOLET);
			return this;
		}

		/** supported by: COMMONS */
		public Builder VISUALFILECHANGE() {
			set.add(VISUALFILECHANGE);
			return this;
		}

		/** supported by: EN */
		public Builder WPCLEANER() {
			set.add(WPCLEANER);
			return this;
		}

		/** supported by: EN */
		public Builder WIKILOOP_BATTLEFIELD() {
			set.add(WIKILOOP_BATTLEFIELD);
			return this;
		}

		/** supported by: COMMONS */
		public Builder WIKIPORTRAITS_WEB_UPLOADER() {
			set.add(WIKIPORTRAITS_WEB_UPLOADER);
			return this;
		}

		/** supported by: EN */
		public Builder WIKISHIELD_SCRIPT() {
			set.add(WIKISHIELD_SCRIPT);
			return this;
		}

		/** supported by: EN */
		public Builder XFDCLOSER() {
			set.add(XFDCLOSER);
			return this;
		}

		/** supported by: EN */
		public Builder BOT_TRIAL() {
			set.add(BOT_TRIAL);
			return this;
		}

		/** supported by: EN */
		public Builder CHANGING_TIME_OR_DURATION() {
			set.add(CHANGING_TIME_OR_DURATION);
			return this;
		}

		public Builder CONVENIENT_DISCUSSIONS() {
			set.add(CONVENIENT_DISCUSSIONS);
			return this;
		}

		/** supported by: EN */
		public Builder EDITPROTECTEDHELPER() {
			set.add(EDITPROTECTEDHELPER);
			return this;
		}

		/** supported by: EN */
		public Builder EVEN_MORE_FIRENOT() {
			set.add(EVEN_MORE_FIRENOT);
			return this;
		}

		/** supported by: EN */
		public Builder EXCESSIVE_WHITESPACE() {
			set.add(EXCESSIVE_WHITESPACE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder EXIF_CAMERA() {
			set.add(EXIF_CAMERA);
			return this;
		}

		/** supported by: COMMONS */
		public Builder EXIF_LOCATION() {
			set.add(EXIF_LOCATION);
			return this;
		}

		/** supported by: EN */
		public Builder FIXED_LINT_ERRORS() {
			set.add(FIXED_LINT_ERRORS);
			return this;
		}

		/** supported by: COMMONS */
		public Builder FLICKR2COMMONS() {
			set.add(FLICKR2COMMONS);
			return this;
		}

		/** supported by: EN */
		public Builder HUGGLE() {
			set.add(HUGGLE);
			return this;
		}

		/** supported by: EN */
		public Builder INVALID_TIMEDTEXT_EDIT() {
			set.add(INVALID_TIMEDTEXT_EDIT);
			return this;
		}

		/** supported by: EN */
		public Builder LARGE_NON_FREE_FILE() {
			set.add(LARGE_NON_FREE_FILE);
			return this;
		}

		/** supported by: EN */
		public Builder MASSMOVE() {
			set.add(MASSMOVE);
			return this;
		}

		/** supported by: EN */
		public Builder MOVETODRAFT() {
			set.add(MOVETODRAFT);
			return this;
		}

		/** supported by: EN */
		public Builder NEW_USER_MOVE_INTO_MAINSPACE() {
			set.add(NEW_USER_MOVE_INTO_MAINSPACE);
			return this;
		}

		/** supported by: EN */
		public Builder NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE() {
			set.add(NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE);
			return this;
		}

		/** supported by: EN */
		public Builder OOZE() {
			set.add(OOZE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OPENAI_CODEX() {
			set.add(OPENAI_CODEX);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OPENREFINE() {
			set.add(OPENREFINE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OPENREFINE_3_6() {
			set.add(OPENREFINE_3_6);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OPENREFINE_3_7() {
			set.add(OPENREFINE_3_7);
			return this;
		}

		/** supported by: COMMONS */
		public Builder OPENREFINE_3_8() {
			set.add(OPENREFINE_3_8);
			return this;
		}

		/** supported by: EN */
		public Builder PAGESWAP() {
			set.add(PAGESWAP);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE() {
			set.add(POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_FORMATTING_ISSUES() {
			set.add(POSSIBLE_FORMATTING_ISSUES);
			return this;
		}

		/** supported by: EN */
		public Builder POSSIBLE_GEOGRAPHIC_NAME_CHANGE() {
			set.add(POSSIBLE_GEOGRAPHIC_NAME_CHANGE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder POSSIBLY_OUT_OF_SCOPE() {
			set.add(POSSIBLY_OUT_OF_SCOPE);
			return this;
		}

		/** supported by: COMMONS */
		public Builder POTY_SCRIPT() {
			set.add(POTY_SCRIPT);
			return this;
		}

		/** supported by: EN */
		public Builder PRONOUN_CHANGE() {
			set.add(PRONOUN_CHANGE);
			return this;
		}

		/** supported by: EN */
		public Builder RAPID_DATE_FORMAT_CHANGES() {
			set.add(RAPID_DATE_FORMAT_CHANGES);
			return this;
		}

		/** supported by: COMMONS */
		public Builder RILLKE_MW_JS_BOT() {
			set.add(RILLKE_MW_JS_BOT);
			return this;
		}

		/** supported by: EN */
		public Builder SELF_PUBLISHED_SOURCE() {
			set.add(SELF_PUBLISHED_SOURCE);
			return this;
		}

		/** supported by: EN */
		public Builder SELF_PUBLISHED_BLOG() {
			set.add(SELF_PUBLISHED_BLOG);
			return this;
		}

		/** supported by: EN */
		public Builder SHORTDESC_HELPER() {
			set.add(SHORTDESC_HELPER);
			return this;
		}

		/** supported by: COMMONS */
		public Builder SUNFLOWER() {
			set.add(SUNFLOWER);
			return this;
		}

		/** supported by: EN */
		public Builder TALK_BANNER_SHELL_CONVERSION() {
			set.add(TALK_BANNER_SHELL_CONVERSION);
			return this;
		}

		/** supported by: COMMONS */
		public Builder TEMPLATE_REMOVED() {
			set.add(TEMPLATE_REMOVED);
			return this;
		}

		/** supported by: EN */
		public Builder TWA_AUTO_EDIT() {
			set.add(TWA_AUTO_EDIT);
			return this;
		}

		/** supported by: EN */
		public Builder TWA_GUIDED_EDIT() {
			set.add(TWA_GUIDED_EDIT);
			return this;
		}

		/** supported by: EN, COMMONS */
		public Builder TWINKLE() {
			set.add(TWINKLE);
			return this;
		}

		/** supported by: EN */
		public Builder WAWB() {
			set.add(WAWB);
			return this;
		}

		/** supported by: COMMONS */
		public Builder WIKIDATA_FOR_FIREFOX() {
			set.add(WIKIDATA_FOR_FIREFOX);
			return this;
		}

		/** supported by: COMMONS */
		public Builder WIKIDATA_FOR_WEB() {
			set.add(WIKIDATA_FOR_WEB);
			return this;
		}
	}
}
