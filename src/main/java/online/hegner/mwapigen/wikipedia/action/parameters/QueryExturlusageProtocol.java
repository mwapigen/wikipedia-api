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

/**
 * Protocol of the URL. If empty and <var>euquery</var> is set, the protocol is <kbd>http</kbd> and
 * <kbd>https</kbd>. Leave both this and <var>euquery</var> empty to list all external links.
 */
@Getter
@RequiredArgsConstructor
public enum QueryExturlusageProtocol {
	EMPTY("", Site.SET_ALL),
	BITCOIN("bitcoin", Site.SET_ALL),
	FTP("ftp", Site.SET_ALL),
	FTPS("ftps", Site.SET_ALL),
	GEO("geo", Site.SET_ALL),
	GIT("git", Site.SET_ALL),
	GOPHER("gopher", Site.SET_ALL),
	HTTP("http", Site.SET_ALL),
	HTTPS("https", Site.SET_ALL),
	IRC("irc", Site.SET_ALL),
	IRCS("ircs", Site.SET_ALL),
	MAGNET("magnet", Site.SET_ALL),
	MAILTO("mailto", Site.SET_ALL),
	MATRIX("matrix", Site.SET_ALL),
	MMS("mms", Site.SET_ALL),
	NEWS("news", Site.SET_ALL),
	NNTP("nntp", Site.SET_ALL),
	REDIS("redis", Site.SET_ALL),
	SFTP("sftp", Site.SET_ALL),
	SIP("sip", Site.SET_ALL),
	SIPS("sips", Site.SET_ALL),
	SMS("sms", Site.SET_ALL),
	SSH("ssh", Site.SET_ALL),
	SVN("svn", Site.SET_ALL),
	TEL("tel", Site.SET_ALL),
	TELNET("telnet", Site.SET_ALL),
	URN("urn", Site.SET_ALL),
	WIKIPEDIA("wikipedia", Site.SET_ALL),
	WORLDWIND("worldwind", Site.SET_ALL),
	XMPP("xmpp", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
