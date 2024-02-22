package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ElectionGetDto {



    private ValidVotersDto role;


}
