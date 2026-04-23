package org.shop;

import org.shop.model.TurtleInstruction;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

@Path("/instruction")
public class TurtleCommsResource {

    private static final Logger LOG = Logger.getLogger(TurtleCommsResource.class);

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response receiveInstruction(TurtleInstruction instruction) {
        // Log the incoming command for the HAL8000 logs
        LOG.infof("Processing instruction: seq: %s, instruction:  %s, checksum:  %s", 
                  instruction.seq, instruction.instruction, instruction.checksum );

        // Logic to interface with the turtle hardware would go here
        
        return Response.accepted(instruction).build();
    }
}