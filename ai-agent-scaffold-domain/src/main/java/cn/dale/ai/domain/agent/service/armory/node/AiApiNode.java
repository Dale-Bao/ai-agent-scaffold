package cn.dale.ai.domain.agent.service.armory.node;

import cn.bugstack.wrench.design.framework.tree.StrategyHandler;
import cn.dale.ai.domain.agent.model.entity.ArmoryCommandEntity;
import cn.dale.ai.domain.agent.model.valobj.AiAgentRegisterVO;
import cn.dale.ai.domain.agent.service.armory.AbstractArmorySupport;
import cn.dale.ai.domain.agent.service.armory.factory.DefaultArmoryFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AiApiNode extends AbstractArmorySupport {
    @Override
    protected AiAgentRegisterVO doApply(ArmoryCommandEntity requestParameter, DefaultArmoryFactory.DynamicContext dynamicContext) throws Exception {
        //编写AiApi构建
        //路由到下一个节点，如果不需要路由，就return结果
        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<ArmoryCommandEntity, DefaultArmoryFactory.DynamicContext, AiAgentRegisterVO> get(ArmoryCommandEntity requestParameter, DefaultArmoryFactory.DynamicContext dynamicContext) throws Exception {

        //如果不需要下一个节点，可以配置defaultStrategyHandler
        return defaultStrategyHandler;
    }
}
