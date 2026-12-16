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

/** Change tags to apply to the log entries generated for this action. */
@Getter
@RequiredArgsConstructor
public enum PagetriageactionTags {
	AFCH("AFCH", java.util.EnumSet.of(Site.EN)),
	AI_GENERATED_SOURCE("AI-generated source", java.util.EnumSet.of(Site.EN)),
	AWB("AWB", java.util.EnumSet.of(Site.EN)),
	ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE(
			"Addition of protection template to non-protected page", java.util.EnumSet.of(Site.EN)),
	ANTIVANDAL_SCRIPT("AntiVandal script", java.util.EnumSet.of(Site.EN)),
	CVPI("CVPI", java.util.EnumSet.of(Site.EN)),
	CW_ENGLISH_CONVERTER("CW-English-Converter", java.util.EnumSet.of(Site.EN)),
	DEPUTY("Deputy", java.util.EnumSet.of(Site.EN)),
	HOTCAT("HotCat", java.util.EnumSet.of(Site.EN)),
	JWB("JWB", java.util.EnumSet.of(Site.EN)),
	NEW_USER_ADDING_PROTECTION_TEMPLATE(
			"New user adding protection template", java.util.EnumSet.of(Site.EN)),
	NEWCOMER_TASK("Newcomer task", java.util.EnumSet.of(Site.EN)),
	ONECLICKARCHIVER("OneClickArchiver", java.util.EnumSet.of(Site.EN)),
	PROVEIT_EDIT("ProveIt edit", java.util.EnumSet.of(Site.EN)),
	REDWARN("RedWarn", java.util.EnumSet.of(Site.EN)),
	RFC("RfC", java.util.EnumSet.of(Site.EN)),
	ULTRAVIOLET("Ultraviolet", java.util.EnumSet.of(Site.EN)),
	WPCLEANER("WPCleaner", java.util.EnumSet.of(Site.EN)),
	WIKILOOP_BATTLEFIELD("WikiLoop Battlefield", java.util.EnumSet.of(Site.EN)),
	WIKISHIELD_SCRIPT("WikiShield script", java.util.EnumSet.of(Site.EN)),
	XFDCLOSER("XFDcloser", java.util.EnumSet.of(Site.EN)),
	BOT_TRIAL("bot trial", java.util.EnumSet.of(Site.EN)),
	CHANGING_TIME_OR_DURATION("changing time or duration", java.util.EnumSet.of(Site.EN)),
	CONVENIENT_DISCUSSIONS("convenient-discussions", java.util.EnumSet.of(Site.EN)),
	EDITPROTECTEDHELPER("editProtectedHelper", java.util.EnumSet.of(Site.EN)),
	EVEN_MORE_FIRENOT("even more fire!", java.util.EnumSet.of(Site.EN)),
	EXCESSIVE_WHITESPACE("excessive whitespace", java.util.EnumSet.of(Site.EN)),
	FIXED_LINT_ERRORS("fixed lint errors", java.util.EnumSet.of(Site.EN)),
	HUGGLE("huggle", java.util.EnumSet.of(Site.EN)),
	INVALID_TIMEDTEXT_EDIT("invalid-timedtext-edit", java.util.EnumSet.of(Site.EN)),
	LARGE_NON_FREE_FILE("large non-free file", java.util.EnumSet.of(Site.EN)),
	MASSMOVE("massmove", java.util.EnumSet.of(Site.EN)),
	MOVETODRAFT("moveToDraft", java.util.EnumSet.of(Site.EN)),
	NEW_USER_MOVE_INTO_MAINSPACE("new user move into mainspace", java.util.EnumSet.of(Site.EN)),
	NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE(
			"new user moving page out of userspace", java.util.EnumSet.of(Site.EN)),
	OOZE("ooze", java.util.EnumSet.of(Site.EN)),
	PAGESWAP("pageswap", java.util.EnumSet.of(Site.EN)),
	POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE(
			"possible birth or death date change", java.util.EnumSet.of(Site.EN)),
	POSSIBLE_FORMATTING_ISSUES("possible formatting issues", java.util.EnumSet.of(Site.EN)),
	POSSIBLE_GEOGRAPHIC_NAME_CHANGE(
			"possible geographic name change", java.util.EnumSet.of(Site.EN)),
	PRONOUN_CHANGE("pronoun-change", java.util.EnumSet.of(Site.EN)),
	RAPID_DATE_FORMAT_CHANGES("rapid date format changes", java.util.EnumSet.of(Site.EN)),
	SELF_PUBLISHED_SOURCE("self-published source", java.util.EnumSet.of(Site.EN)),
	SELF_PUBLISHED_BLOG("self-published-blog", java.util.EnumSet.of(Site.EN)),
	SHORTDESC_HELPER("shortdesc helper", java.util.EnumSet.of(Site.EN)),
	TALK_BANNER_SHELL_CONVERSION("talk banner shell conversion", java.util.EnumSet.of(Site.EN)),
	TWA_AUTO_EDIT("twa-auto-edit", java.util.EnumSet.of(Site.EN)),
	TWA_GUIDED_EDIT("twa-guided-edit", java.util.EnumSet.of(Site.EN)),
	TWINKLE("twinkle", java.util.EnumSet.of(Site.EN)),
	WAWB("wAwB", java.util.EnumSet.of(Site.EN));
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<PagetriageactionTags> set = EnumSet.noneOf(PagetriageactionTags.class);

		public PagetriageactionTags[] build() {
			return set.toArray(PagetriageactionTags[]::new);
		}

		public Builder AFCH() {
			set.add(AFCH);
			return this;
		}

		public Builder AI_GENERATED_SOURCE() {
			set.add(AI_GENERATED_SOURCE);
			return this;
		}

		public Builder AWB() {
			set.add(AWB);
			return this;
		}

		public Builder ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE() {
			set.add(ADDITION_OF_PROTECTION_TEMPLATE_TO_NON_PROTECTED_PAGE);
			return this;
		}

		public Builder ANTIVANDAL_SCRIPT() {
			set.add(ANTIVANDAL_SCRIPT);
			return this;
		}

		public Builder CVPI() {
			set.add(CVPI);
			return this;
		}

		public Builder CW_ENGLISH_CONVERTER() {
			set.add(CW_ENGLISH_CONVERTER);
			return this;
		}

		public Builder DEPUTY() {
			set.add(DEPUTY);
			return this;
		}

		public Builder HOTCAT() {
			set.add(HOTCAT);
			return this;
		}

		public Builder JWB() {
			set.add(JWB);
			return this;
		}

		public Builder NEW_USER_ADDING_PROTECTION_TEMPLATE() {
			set.add(NEW_USER_ADDING_PROTECTION_TEMPLATE);
			return this;
		}

		public Builder NEWCOMER_TASK() {
			set.add(NEWCOMER_TASK);
			return this;
		}

		public Builder ONECLICKARCHIVER() {
			set.add(ONECLICKARCHIVER);
			return this;
		}

		public Builder PROVEIT_EDIT() {
			set.add(PROVEIT_EDIT);
			return this;
		}

		public Builder REDWARN() {
			set.add(REDWARN);
			return this;
		}

		public Builder RFC() {
			set.add(RFC);
			return this;
		}

		public Builder ULTRAVIOLET() {
			set.add(ULTRAVIOLET);
			return this;
		}

		public Builder WPCLEANER() {
			set.add(WPCLEANER);
			return this;
		}

		public Builder WIKILOOP_BATTLEFIELD() {
			set.add(WIKILOOP_BATTLEFIELD);
			return this;
		}

		public Builder WIKISHIELD_SCRIPT() {
			set.add(WIKISHIELD_SCRIPT);
			return this;
		}

		public Builder XFDCLOSER() {
			set.add(XFDCLOSER);
			return this;
		}

		public Builder BOT_TRIAL() {
			set.add(BOT_TRIAL);
			return this;
		}

		public Builder CHANGING_TIME_OR_DURATION() {
			set.add(CHANGING_TIME_OR_DURATION);
			return this;
		}

		public Builder CONVENIENT_DISCUSSIONS() {
			set.add(CONVENIENT_DISCUSSIONS);
			return this;
		}

		public Builder EDITPROTECTEDHELPER() {
			set.add(EDITPROTECTEDHELPER);
			return this;
		}

		public Builder EVEN_MORE_FIRENOT() {
			set.add(EVEN_MORE_FIRENOT);
			return this;
		}

		public Builder EXCESSIVE_WHITESPACE() {
			set.add(EXCESSIVE_WHITESPACE);
			return this;
		}

		public Builder FIXED_LINT_ERRORS() {
			set.add(FIXED_LINT_ERRORS);
			return this;
		}

		public Builder HUGGLE() {
			set.add(HUGGLE);
			return this;
		}

		public Builder INVALID_TIMEDTEXT_EDIT() {
			set.add(INVALID_TIMEDTEXT_EDIT);
			return this;
		}

		public Builder LARGE_NON_FREE_FILE() {
			set.add(LARGE_NON_FREE_FILE);
			return this;
		}

		public Builder MASSMOVE() {
			set.add(MASSMOVE);
			return this;
		}

		public Builder MOVETODRAFT() {
			set.add(MOVETODRAFT);
			return this;
		}

		public Builder NEW_USER_MOVE_INTO_MAINSPACE() {
			set.add(NEW_USER_MOVE_INTO_MAINSPACE);
			return this;
		}

		public Builder NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE() {
			set.add(NEW_USER_MOVING_PAGE_OUT_OF_USERSPACE);
			return this;
		}

		public Builder OOZE() {
			set.add(OOZE);
			return this;
		}

		public Builder PAGESWAP() {
			set.add(PAGESWAP);
			return this;
		}

		public Builder POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE() {
			set.add(POSSIBLE_BIRTH_OR_DEATH_DATE_CHANGE);
			return this;
		}

		public Builder POSSIBLE_FORMATTING_ISSUES() {
			set.add(POSSIBLE_FORMATTING_ISSUES);
			return this;
		}

		public Builder POSSIBLE_GEOGRAPHIC_NAME_CHANGE() {
			set.add(POSSIBLE_GEOGRAPHIC_NAME_CHANGE);
			return this;
		}

		public Builder PRONOUN_CHANGE() {
			set.add(PRONOUN_CHANGE);
			return this;
		}

		public Builder RAPID_DATE_FORMAT_CHANGES() {
			set.add(RAPID_DATE_FORMAT_CHANGES);
			return this;
		}

		public Builder SELF_PUBLISHED_SOURCE() {
			set.add(SELF_PUBLISHED_SOURCE);
			return this;
		}

		public Builder SELF_PUBLISHED_BLOG() {
			set.add(SELF_PUBLISHED_BLOG);
			return this;
		}

		public Builder SHORTDESC_HELPER() {
			set.add(SHORTDESC_HELPER);
			return this;
		}

		public Builder TALK_BANNER_SHELL_CONVERSION() {
			set.add(TALK_BANNER_SHELL_CONVERSION);
			return this;
		}

		public Builder TWA_AUTO_EDIT() {
			set.add(TWA_AUTO_EDIT);
			return this;
		}

		public Builder TWA_GUIDED_EDIT() {
			set.add(TWA_GUIDED_EDIT);
			return this;
		}

		public Builder TWINKLE() {
			set.add(TWINKLE);
			return this;
		}

		public Builder WAWB() {
			set.add(WAWB);
			return this;
		}
	}
}
