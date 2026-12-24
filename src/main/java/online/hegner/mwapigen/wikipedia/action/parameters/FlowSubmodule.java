package online.hegner.mwapigen.wikipedia.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.wikipedia.Site;
import online.hegner.mwapigen.wikipedia.action.common.Module;
import online.hegner.mwapigen.wikipedia.action.common.Submodule;
import online.hegner.mwapigen.wikipedia.common.ApiResponse;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import online.hegner.mwapigen.wikipedia.action.modules.FlowEditHeader;
import online.hegner.mwapigen.wikipedia.action.modules.FlowEditPost;
import online.hegner.mwapigen.wikipedia.action.modules.FlowEditTitle;
import online.hegner.mwapigen.wikipedia.action.modules.FlowEditTopicSummary;
import online.hegner.mwapigen.wikipedia.action.modules.FlowLockTopic;
import online.hegner.mwapigen.wikipedia.action.modules.FlowModeratePost;
import online.hegner.mwapigen.wikipedia.action.modules.FlowModerateTopic;
import online.hegner.mwapigen.wikipedia.action.modules.FlowNewTopic;
import online.hegner.mwapigen.wikipedia.action.modules.FlowReply;
import online.hegner.mwapigen.wikipedia.action.modules.FlowUndoEditHeader;
import online.hegner.mwapigen.wikipedia.action.modules.FlowUndoEditPost;
import online.hegner.mwapigen.wikipedia.action.modules.FlowUndoEditTopicSummary;
import online.hegner.mwapigen.wikipedia.action.modules.FlowViewHeader;
import online.hegner.mwapigen.wikipedia.action.modules.FlowViewPost;
import online.hegner.mwapigen.wikipedia.action.modules.FlowViewPostHistory;
import online.hegner.mwapigen.wikipedia.action.modules.FlowViewTopic;
import online.hegner.mwapigen.wikipedia.action.modules.FlowViewTopicHistory;
import online.hegner.mwapigen.wikipedia.action.modules.FlowViewTopicSummary;
import online.hegner.mwapigen.wikipedia.action.modules.FlowViewTopiclist;

/** The Structured Discussions submodule to invoke. */
@Getter
@RequiredArgsConstructor
public enum FlowSubmodule {
	EDIT_HEADER(
			"edit-header",
			FlowEditHeader.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	EDIT_POST(
			"edit-post",
			FlowEditPost.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	EDIT_TITLE(
			"edit-title",
			FlowEditTitle.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	EDIT_TOPIC_SUMMARY(
			"edit-topic-summary",
			FlowEditTopicSummary.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	LOCK_TOPIC(
			"lock-topic",
			FlowLockTopic.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	MODERATE_POST(
			"moderate-post",
			FlowModeratePost.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	MODERATE_TOPIC(
			"moderate-topic",
			FlowModerateTopic.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	NEW_TOPIC(
			"new-topic",
			FlowNewTopic.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	REPLY(
			"reply",
			FlowReply.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	UNDO_EDIT_HEADER(
			"undo-edit-header",
			FlowUndoEditHeader.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	UNDO_EDIT_POST(
			"undo-edit-post",
			FlowUndoEditPost.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	UNDO_EDIT_TOPIC_SUMMARY(
			"undo-edit-topic-summary",
			FlowUndoEditTopicSummary.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	VIEW_HEADER(
			"view-header",
			FlowViewHeader.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	VIEW_POST(
			"view-post",
			FlowViewPost.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	VIEW_POST_HISTORY(
			"view-post-history",
			FlowViewPostHistory.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	VIEW_TOPIC(
			"view-topic",
			FlowViewTopic.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	VIEW_TOPIC_HISTORY(
			"view-topic-history",
			FlowViewTopicHistory.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	VIEW_TOPIC_SUMMARY(
			"view-topic-summary",
			FlowViewTopicSummary.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG)),
	VIEW_TOPICLIST(
			"view-topiclist",
			FlowViewTopiclist.class,
			java.util.EnumSet.of(
					Site.EN_WIKTIONARY, Site.FR, Site.COMMONS, Site.WIKIDATA, Site.MWORG));
	private final String jsonValue;
	private final Class<? extends FlowSubmoduleModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static interface FlowSubmoduleModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE> {}

	public static class FlowSubmoduleSubmodule
			extends Submodule<FlowSubmodule, FlowSubmoduleModule<?>> {
		public FlowSubmoduleSubmodule(FlowSubmodule k, FlowSubmoduleModule<?> v) {
			super(k, v);
		}
	}

	public static FlowSubmoduleSubmodule createSubmodule(FlowSubmoduleModule<?> module) {
		return new FlowSubmoduleSubmodule(
				switch (module) {
					case FlowEditHeader g -> EDIT_HEADER;
					case FlowEditPost g -> EDIT_POST;
					case FlowEditTitle g -> EDIT_TITLE;
					case FlowEditTopicSummary g -> EDIT_TOPIC_SUMMARY;
					case FlowLockTopic g -> LOCK_TOPIC;
					case FlowModeratePost g -> MODERATE_POST;
					case FlowModerateTopic g -> MODERATE_TOPIC;
					case FlowNewTopic g -> NEW_TOPIC;
					case FlowReply g -> REPLY;
					case FlowUndoEditHeader g -> UNDO_EDIT_HEADER;
					case FlowUndoEditPost g -> UNDO_EDIT_POST;
					case FlowUndoEditTopicSummary g -> UNDO_EDIT_TOPIC_SUMMARY;
					case FlowViewHeader g -> VIEW_HEADER;
					case FlowViewPost g -> VIEW_POST;
					case FlowViewPostHistory g -> VIEW_POST_HISTORY;
					case FlowViewTopic g -> VIEW_TOPIC;
					case FlowViewTopicHistory g -> VIEW_TOPIC_HISTORY;
					case FlowViewTopicSummary g -> VIEW_TOPIC_SUMMARY;
					case FlowViewTopiclist g -> VIEW_TOPICLIST;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<FlowSubmoduleSubmodule> createSubmodule(FlowSubmoduleModule<?>... modules) {
		var result = new ArrayList<FlowSubmoduleSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}
}
