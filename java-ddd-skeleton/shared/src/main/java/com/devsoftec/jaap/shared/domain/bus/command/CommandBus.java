package com.devsoftec.jaap.shared.domain.bus.command;

public interface CommandBus {
	void dispatch(Command command) throws CommandHandlerExecutionError;
}
