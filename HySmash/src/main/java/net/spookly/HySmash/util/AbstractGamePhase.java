package net.spookly.HySmash.util;

import com.hypixel.hytale.server.core.HytaleServer;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import net.spookly.phase.GamePhase;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@Accessors(fluent = true, chain = false)
public abstract class AbstractGamePhase implements GamePhase {

	@Getter
	@Setter
	protected Integer counter = 0;
	protected ScheduledFuture<?> scheduler;

	public AbstractGamePhase(int counter) {
		this.counter = counter;
	}

	public void startPhase() {
		scheduler = HytaleServer.SCHEDULED_EXECUTOR.scheduleAtFixedRate(
				() -> {
					counter++;
				},
				0,
				1,
				TimeUnit.SECONDS);
	};

	public void endPhase(){
		scheduler.cancel(true);
	};

	public void setCounter(int counter) {
		this.counter = counter;
	}

	public int getCounter() {
		return counter;
	}
}