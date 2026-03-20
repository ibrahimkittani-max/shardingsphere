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

package org.apache.shardingsphere.encrypt.yaml.swapper.rule;

import org.apache.shardingsphere.encrypt.config.rule.EncryptColumnItemRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptColumnItemRuleConfiguration;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class YamlEncryptColumnItemRuleConfigurationSwapperTest {
    
    private final YamlEncryptColumnItemRuleConfigurationSwapper swapper = new YamlEncryptColumnItemRuleConfigurationSwapper();
    
    @Test
    void assertSwapToYamlConfiguration() {
        EncryptColumnItemRuleConfiguration data = new EncryptColumnItemRuleConfiguration("cipher_col", "aes_encryptor");
        YamlEncryptColumnItemRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getName(), is("cipher_col"));
        assertThat(actual.getEncryptorName(), is("aes_encryptor"));
    }
    
    @Test
    void assertSwapToObject() {
        YamlEncryptColumnItemRuleConfiguration yamlConfig = new YamlEncryptColumnItemRuleConfiguration();
        yamlConfig.setName("cipher_col");
        yamlConfig.setEncryptorName("aes_encryptor");
        EncryptColumnItemRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertThat(actual.getName(), is("cipher_col"));
        assertThat(actual.getEncryptorName(), is("aes_encryptor"));
    }
}
