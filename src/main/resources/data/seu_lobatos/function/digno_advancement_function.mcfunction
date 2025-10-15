

/* imports omitted */

public class DignoFuntion {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			boolean _setval = true;
			entity.getCapability(SeuLobatosModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.Is_worth_of_true_espada_lobatal = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}