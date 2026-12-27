package computer.heather.serverstarted;


import computer.heather.goagnostic.api.annotations.Mod;
import computer.heather.goagnostic.api.annotations.Mod.Target;
import computer.heather.goagnostic.api.baseclasses.GoAgnosticMod;
import computer.heather.serverstarted.config.ConfigManager;

@Mod(group = "computer.heather.serverstarted", modName = "Server Started!", modid = "serverstarted", targets = { Target.ALL }, version = "1.1")
public class ServerStarted extends GoAgnosticMod
{

    public static Logger LOGGER;


    public ServerStarted(String modName, String modId, Logger logger) throws Exception {
        super(modName, modId, logger);
        LOGGER = logger;
    }



    private static int ticks = 0;

    @Override
    public void onServerStarting()
    {
        // Do something when the server starts
        ConfigManager.loadOrCreateConfig();
        
        
    }



    @Override
    public void serverTick() {
        ticks++;
        if (ticks == ConfigManager.delay.get() && ConfigManager.enabled.get()) {
            LOGGER.info(ConfigManager.message.get());
        }
    }


}
