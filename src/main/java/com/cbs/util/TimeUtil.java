package com.cbs.util;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimeUtil {
	
	
	public static Instant convertToUtc(LocalDateTime localDateTime, String timezone) {

		ZoneId zoneId = ZoneId.of(timezone);

		return localDateTime.atZone(zoneId).toInstant();
	}

	
	
	public static ZonedDateTime convertToLocal(Instant instant, String timezone) {
		return instant.atZone(ZoneId.of(timezone));
	}
}
