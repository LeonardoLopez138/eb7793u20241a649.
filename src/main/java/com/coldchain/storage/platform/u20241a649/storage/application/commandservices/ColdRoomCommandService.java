package com.coldchain.storage.platform.u20241a649.storage.application.commandservices;

import com.coldchain.storage.platform.u20241a649.storage.application.commands.SeedColdRoomsCommand;

public interface ColdRoomCommandService {

    void handle(SeedColdRoomsCommand command);
}
