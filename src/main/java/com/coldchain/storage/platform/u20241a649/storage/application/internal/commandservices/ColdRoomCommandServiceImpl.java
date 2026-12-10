package com.coldchain.storage.platform.u20241a649.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.CapacityUnit;
import com.coldchain.storage.platform.u20241a649.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u20241a649.storage.application.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u20241a649.storage.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u20241a649.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241a649.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ColdRoomCommandServiceImpl implements ColdRoomCommandService {

    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomCommandServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @Override
    @Transactional
    public void handle(SeedColdRoomsCommand command) {
        if (coldRoomRepository.count() > 0) {
            return;
        }
        var rooms = List.of(
                newRoom("CC-420001", "LIM01", "12000", CapacityUnit.KG),
                newRoom("CC-420002", "LIM02", "85.5", CapacityUnit.TON),
                newRoom("CC-420003", "LIM03", "0", CapacityUnit.KG),
                newRoom("CC-420004", "LIM04", "6450.75", CapacityUnit.KG));
        rooms.forEach(coldRoomRepository::save);
    }

    private ColdRoom newRoom(String roomCode, String locationCode, String amount, CapacityUnit unit) {
        return new ColdRoom(roomCode, locationCode, new StorageCapacity(new BigDecimal(amount), unit));
    }
}
