package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.GateStatus;
import org.example.enums.GateType;
@Getter
@Setter
@Builder
public class Gate {
    private String gateId;
    private GateStatus status;
    private GateType type;
}
