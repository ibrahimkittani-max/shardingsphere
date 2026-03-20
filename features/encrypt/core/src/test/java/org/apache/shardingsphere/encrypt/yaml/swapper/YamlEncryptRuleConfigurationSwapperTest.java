/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.shardingsphere.encrypt.yaml.swapper;

import org.apache.shardingsphere.encrypt.config.EncryptRuleConfiguration;
import org.apache.shardingsphere.encrypt.config.rule.EncryptColumnItemRuleConfiguration;
import org.apache.shardingsphere.encrypt.config.rule.EncryptColumnRuleConfiguration;
import org.apache.shardingsphere.encrypt.config.rule.EncryptTableRuleConfiguration;
import org.apache.shardingsphere.encrypt.constant.EncryptOrder;
import org.apache.shardingsphere.encrypt.yaml.config.YamlEncryptRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptColumnItemRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptColumnRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptTableRuleConfiguration;
import org.apache.shardingsphere.infra.algorithm.core.config.AlgorithmConfiguration;
import org.apache.shardingsphere.infra.algorithm.core.yaml.YamlAlgorithmConfiguration;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertTrue;

class YamlEncryptRuleConfigurationSwapperTest {
    
    private final YamlEncryptRuleConfigurationSwapper swapper = new YamlEncryptRuleConfigurationSwapper();
    
    @Test
    void assertSwapToYamlConfiguration() {
        EncryptColumnRuleConfiguration columnConfig = new EncryptColumnRuleConfiguration("col", new EncryptColumnItemRuleConfiguration("cipher_col", "aes_encryptor"));
        EncryptTableRuleConfiguration tableConfig = new EncryptTableRuleConfiguration("t_order", Collections.singleton(columnConfig));
        Map<String, AlgorithmConfiguration> encryptors = new LinkedHashMap<>();
        encryptors.put("aes_encryptor", new AlgorithmConfiguration("AES", new Properties()));
        EncryptRuleConfiguration data = new EncryptRuleConfiguration(Collections.singleton(tableConfig), encryptors);
        YamlEncryptRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getTables().size(), is(1));
        assertTrue(actual.getTables().containsKey("t_order"));
        assertThat(actual.getEncryptors().size(), is(1));
        assertTrue(actual.getEncryptors().containsKey("aes_encryptor"));
    }
    
    @Test
    void assertSwapToObject() {
        YamlEncryptRuleConfiguration yamlConfig = new YamlEncryptRuleConfiguration();
        YamlEncryptTableRuleConfiguration yamlTableConfig = new YamlEncryptTableRuleConfiguration();
        YamlEncryptColumnRuleConfiguration yamlColumnConfig = new YamlEncryptColumnRuleConfiguration();
        YamlEncryptColumnItemRuleConfiguration yamlCipherConfig = new YamlEncryptColumnItemRuleConfiguration();
        yamlCipherConfig.setName("cipher_col");
        yamlCipherConfig.setEncryptorName("aes_encryptor");
        yamlColumnConfig.setCipher(yamlCipherConfig);
        yamlTableConfig.getColumns().put("col", yamlColumnConfig);
        yamlConfig.getTables().put("t_order", yamlTableConfig);
        YamlAlgorithmConfiguration yamlAlgorithmConfig = new YamlAlgorithmConfiguration();
        yamlAlgorithmConfig.setType("AES");
        yamlAlgorithmConfig.setProps(new Properties());
        yamlConfig.getEncryptors().put("aes_encryptor", yamlAlgorithmConfig);
        EncryptRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertThat(actual.getTables().size(), is(1));
        assertThat(actual.getTables().iterator().next().getName(), is("t_order"));
        assertThat(actual.getEncryptors().size(), is(1));
        assertTrue(actual.getEncryptors().containsKey("aes_encryptor"));
    }
    
    @Test
    void assertSwapToObjectWithEmptyConfig() {
        YamlEncryptRuleConfiguration yamlConfig = new YamlEncryptRuleConfiguration();
        EncryptRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertTrue(actual.getTables().isEmpty());
        assertTrue(actual.getEncryptors().isEmpty());
    }
    
    @Test
    void assertGetTypeClass() {
        assertThat(swapper.getTypeClass(), is(EncryptRuleConfiguration.class));
    }
    
    @Test
    void assertGetRuleTagName() {
        assertThat(swapper.getRuleTagName(), is("ENCRYPT"));
    }
    
    @Test
    void assertGetOrder() {
        assertThat(swapper.getOrder(), is(EncryptOrder.ORDER));
    }
}
