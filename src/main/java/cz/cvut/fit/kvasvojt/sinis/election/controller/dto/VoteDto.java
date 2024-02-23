package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteDto {

  @NotNull(message = "isOnline cannot be blank.")
  private Boolean isOnline;

}
