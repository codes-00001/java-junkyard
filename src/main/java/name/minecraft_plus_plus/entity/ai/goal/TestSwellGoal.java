package name.minecraft_plus_plus.entity.ai.goal;

import name.minecraft_plus_plus.entity.TestCreeper;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

public class TestSwellGoal extends Goal
{
    private final TestCreeper testCreeper;
    private @Nullable LivingEntity target;

    public TestSwellGoal(final TestCreeper testCreeper)
    {
        this.testCreeper = testCreeper;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse()
    {
        LivingEntity target = this.testCreeper.getTarget();
        return this.testCreeper.getSwellDir() > 0 || target != null && !target.isDeadOrDying() && this.testCreeper.distanceToSqr(target) < 9.0;
    }

    @Override
    public void start()
    {
        this.testCreeper.getNavigation().stop();
        this.target = this.testCreeper.getTarget();
    }

    @Override
    public void stop()
    {
        this.target = null;
    }

    @Override
    public boolean requiresUpdateEveryTick()
    {
        return true;
    }

    @Override
    public void tick()
    {
        if (this.target != null && !this.target.isDeadOrDying())
        {
            if (this.testCreeper.distanceToSqr(this.target) > 49.0)
            {
                this.testCreeper.setSwellDir(-1);
            }
            else if (!this.testCreeper.getSensing().hasLineOfSight(this.target))
            {
                this.testCreeper.setSwellDir(-1);
            }
            else
            {
                this.testCreeper.setSwellDir(1);
            }
        } else
        {
            this.testCreeper.setSwellDir(-1);
        }
    }
}
