package com.devsoftec.jaap.shared.domain.bus.command;

public interface CommandHandler<T extends Command> {
	void handle(T command);
}
