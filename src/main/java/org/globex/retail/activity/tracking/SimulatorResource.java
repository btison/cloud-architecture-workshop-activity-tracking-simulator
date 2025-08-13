package org.globex.retail.activity.tracking;

import io.smallrye.mutiny.Uni;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
@Path("/simulate")
public class SimulatorResource {

    @Inject
    SimulatorService simulatorService;

    @POST
    @Path("/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces({ MediaType.TEXT_PLAIN })
    public Uni<Response> simulate(String payload) {
        JsonObject json = new JsonObject(payload);
        int count = json.getInteger("count");
        return simulatorService.simulate(count).onItem().transform(i ->
                Response.status(Response.Status.OK.getStatusCode()).entity("Simulated " + count + " activities").build());
    }

}
